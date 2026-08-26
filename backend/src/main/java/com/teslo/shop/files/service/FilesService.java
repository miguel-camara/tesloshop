package com.teslo.shop.files.service;

import com.google.cloud.storage.Blob;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.teslo.shop.common.exception.ApiBadRequestException;
import com.teslo.shop.config.AppProperties;
import java.io.IOException;
import java.io.InputStream;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FilesService {

    private final Storage storage;
    private final String bucket;
    private final String productsPrefix;

    public FilesService(Storage storage, AppProperties properties) {
        this.storage = storage;
        this.bucket = properties.getGcs().getBucket();
        this.productsPrefix = normalizePrefix(
            properties.getGcs().getProductsPrefix()
        );
    }

    public void uploadProductImage(String fileName, MultipartFile file) {
        upload(objectName(productsPrefix, fileName), file);
    }

    public Resource getStaticProductImage(String imageName) {
        return download(
            objectName(productsPrefix, imageName),
            "No product found with image " + imageName
        );
    }

    private void upload(String objectName, MultipartFile file) {
        try (InputStream inputStream = file.getInputStream()) {
            BlobInfo blobInfo = BlobInfo.newBuilder(
                BlobId.of(bucket, objectName)
            )
                .setContentType(file.getContentType())
                .build();
            storage.createFrom(blobInfo, inputStream);
        } catch (IOException e) {
            throw new RuntimeException("Could not store file " + objectName, e);
        }
    }

    private Resource download(String objectName, String notFoundMessage) {
        Blob blob = storage.get(BlobId.of(bucket, objectName));
        if (blob == null || !blob.exists()) {
            throw new ApiBadRequestException(notFoundMessage);
        }
        String fileName = objectName.substring(objectName.lastIndexOf('/') + 1);
        return new ByteArrayResource(blob.getContent()) {
            @Override
            public String getFilename() {
                return fileName;
            }
        };
    }

    private static String objectName(String prefix, String fileName) {
        return prefix + fileName;
    }

    private static String normalizePrefix(String prefix) {
        if (prefix == null || prefix.isBlank()) {
            return "";
        }
        return prefix.endsWith("/") ? prefix : prefix + "/";
    }
}
