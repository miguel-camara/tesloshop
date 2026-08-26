package com.teslo.shop.files.controller;

import com.teslo.shop.common.exception.ApiBadRequestException;
import com.teslo.shop.config.AppProperties;
import com.teslo.shop.files.service.FilesService;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/files")
public class FilesController {

    private static final Set<String> VALID_EXTENSIONS = Set.of(
        "jpg",
        "jpeg",
        "png",
        "webp"
    );

    private final FilesService filesService;
    private final AppProperties properties;

    public FilesController(
        FilesService filesService,
        AppProperties properties
    ) {
        this.filesService = filesService;
        this.properties = properties;
    }

    @GetMapping("/product/{imageName}")
    public ResponseEntity<Resource> findProductImage(
        @PathVariable String imageName
    ) {
        Resource resource = filesService.getStaticProductImage(imageName);
        return ResponseEntity.ok()
            .contentType(resolveMediaType(imageName))
            .body(resource);
    }

    @PostMapping("/product")
    public Map<String, String> uploadProductImage(
        @RequestParam("file") MultipartFile file
    ) {
        if (file == null || file.isEmpty()) {
            throw new ApiBadRequestException(
                "Make sure that the file is an image"
            );
        }

        String extension = extractExtension(file.getOriginalFilename());
        if (!VALID_EXTENSIONS.contains(extension)) {
            throw new ApiBadRequestException(
                "Make sure that the file is an image"
            );
        }

        String fileName = UUID.randomUUID() + "." + extension;
        filesService.uploadProductImage(fileName, file);

        String secureUrl =
            properties.getHostApi() + "/files/product/" + fileName;
        return Map.of("secureUrl", secureUrl, "fileName", fileName);
    }

    private MediaType resolveMediaType(String fileName) {
        String extension = fileName
            .substring(fileName.lastIndexOf('.') + 1)
            .toLowerCase();
        return switch (extension) {
            case "jpg", "jpeg" -> MediaType.IMAGE_JPEG;
            case "png" -> MediaType.IMAGE_PNG;
            case "webp" -> MediaType.parseMediaType("image/webp");
            default -> MediaType.APPLICATION_OCTET_STREAM;
        };
    }

    private String extractExtension(String originalName) {
        if (originalName == null || !originalName.contains(".")) {
            return "";
        }
        return originalName.substring(originalName.lastIndexOf('.') + 1);
    }
}
