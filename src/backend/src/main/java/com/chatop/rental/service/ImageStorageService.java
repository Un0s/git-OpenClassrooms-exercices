package com.chatop.rental.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.chatop.exception.ImageStorageException;
import com.chatop.exception.InvalidImageException;

@Service
public class ImageStorageService {

    private static final long MAX_IMAGE_SIZE = 5L * 1024 * 1024;

    private final Path uploadDirectory;
    private final String publicBaseUrl;

    public ImageStorageService(
            @Value("${app.uploads.directory}") String uploadDirectory,
            @Value("${app.uploads.public-base-url}") String publicBaseUrl
    ) {
        this.uploadDirectory = Path.of(uploadDirectory).toAbsolutePath().normalize();
        this.publicBaseUrl = publicBaseUrl.replaceAll("/+$", "");
    }

    public String store(MultipartFile image) {
        if (image == null || image.isEmpty()) {
            throw new InvalidImageException("An image file is required");
        }

        if (image.getSize() > MAX_IMAGE_SIZE) {
            throw new InvalidImageException("Image exceeds the 5 MB limit");
        }

        String extension = switch (image.getContentType() == null ? "" : image.getContentType()) {
            case "image/jpeg" ->
                ".jpg";
            case "image/png" ->
                ".png";
            default ->
                throw new InvalidImageException("Only JPEG and PNG images are supported");
        };

        String filename = UUID.randomUUID() + extension;
        Path destination = uploadDirectory.resolve(filename).normalize();

        if (!destination.startsWith(uploadDirectory)) {
            throw new InvalidImageException("Invalid image path");
        }

        try {
            Files.createDirectories(uploadDirectory);
            try (InputStream input = image.getInputStream()) {
                Files.copy(input, destination);
            }
        } catch (IOException exception) {
            throw new ImageStorageException("Could not store image", exception);
        }

        return publicBaseUrl + "/" + filename;
    }
}
