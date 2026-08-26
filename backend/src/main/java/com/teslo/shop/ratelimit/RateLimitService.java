package com.teslo.shop.ratelimit;

import com.teslo.shop.config.RateLimitProperties;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class RateLimitService {

    private final RateLimitProperties properties;
    private final ConcurrentHashMap<String, WindowCounter> counters =
        new ConcurrentHashMap<>();

    public RateLimitService(RateLimitProperties properties) {
        this.properties = properties;
    }

    /**
     * @return seconds until the window resets if limited; {@code 0} if allowed
     */
    public long tryConsume(String key, int limit, int windowSeconds) {
        long now = System.currentTimeMillis();
        long windowMillis = windowSeconds * 1000L;

        WindowCounter counter = counters.compute(key, (k, existing) -> {
            if (existing == null || now - existing.windowStart >= windowMillis) {
                return new WindowCounter(now);
            }
            return existing;
        });

        synchronized (counter) {
            if (now - counter.windowStart >= windowMillis) {
                counter.windowStart = now;
                counter.count.set(0);
            }

            if (counter.count.get() >= limit) {
                long retryAfterMs = windowMillis - (now - counter.windowStart);
                return Math.max(1, (retryAfterMs + 999) / 1000);
            }

            counter.count.incrementAndGet();
        }

        maybeCleanup(now, windowMillis);
        return 0;
    }

    public boolean isEnabled() {
        return properties.isEnabled();
    }

    public int getDefaultLimit() {
        return properties.getDefaultLimit();
    }

    public int getDefaultWindowSeconds() {
        return properties.getDefaultWindowSeconds();
    }

    public int getAuthLimit() {
        return properties.getAuthLimit();
    }

    public int getAuthWindowSeconds() {
        return properties.getAuthWindowSeconds();
    }

    private void maybeCleanup(long now, long windowMillis) {
        if (counters.size() < 1_000 || (now / 1000) % 30 != 0) {
            return;
        }
        Iterator<Map.Entry<String, WindowCounter>> it = counters
            .entrySet()
            .iterator();
        while (it.hasNext()) {
            Map.Entry<String, WindowCounter> entry = it.next();
            if (now - entry.getValue().windowStart >= windowMillis * 2) {
                it.remove();
            }
        }
    }

    private static final class WindowCounter {

        private volatile long windowStart;
        private final AtomicInteger count = new AtomicInteger(0);

        private WindowCounter(long windowStart) {
            this.windowStart = windowStart;
        }
    }
}
