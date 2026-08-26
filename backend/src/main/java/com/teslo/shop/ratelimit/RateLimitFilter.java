package com.teslo.shop.ratelimit;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private static final Set<String> AUTH_PATHS = Set.of(
        "/auth/login",
        "/auth/register"
    );

    private final RateLimitService rateLimitService;
    private final ObjectMapper objectMapper;

    public RateLimitFilter(
        RateLimitService rateLimitService,
        ObjectMapper objectMapper
    ) {
        this.rateLimitService = rateLimitService;
        this.objectMapper = objectMapper;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        if (!rateLimitService.isEnabled()) {
            return true;
        }
        String path = request.getServletPath();
        return (
            path.startsWith("/swagger-ui") ||
            path.startsWith("/v3/api-docs") ||
            path.equals("/error")
        );
    }

    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
    ) throws ServletException, IOException {
        String path = request.getServletPath();
        String clientIp = resolveClientIp(request);
        boolean authRoute = AUTH_PATHS.contains(path);

        String key;
        int limit;
        int windowSeconds;
        if (authRoute) {
            key = "auth:" + clientIp + ":" + path;
            limit = rateLimitService.getAuthLimit();
            windowSeconds = rateLimitService.getAuthWindowSeconds();
        } else {
            key = "api:" + clientIp;
            limit = rateLimitService.getDefaultLimit();
            windowSeconds = rateLimitService.getDefaultWindowSeconds();
        }

        long retryAfterSeconds = rateLimitService.tryConsume(
            key,
            limit,
            windowSeconds
        );
        if (retryAfterSeconds > 0) {
            writeTooManyRequests(response, retryAfterSeconds);
            return;
        }

        filterChain.doFilter(request, response);
    }

    private String resolveClientIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }
        String realIp = request.getHeader("X-Real-IP");
        if (realIp != null && !realIp.isBlank()) {
            return realIp.trim();
        }
        return request.getRemoteAddr();
    }

    private void writeTooManyRequests(
        HttpServletResponse response,
        long retryAfterSeconds
    ) throws IOException {
        response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setHeader("Retry-After", String.valueOf(retryAfterSeconds));
        objectMapper.writeValue(
            response.getOutputStream(),
            Map.of(
                "statusCode",
                429,
                "message",
                "Too many requests",
                "error",
                "Too Many Requests"
            )
        );
    }
}
