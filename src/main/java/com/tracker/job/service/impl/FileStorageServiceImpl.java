package com.tracker.job.service.impl;

import com.tracker.job.exception.BadRequestException;
import com.tracker.job.exception.FileStorageException;
import com.tracker.job.exception.ResourceNotFoundException;
import com.tracker.job.service.FileStorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.*;
import java.util.Objects;

/**
 * FileStorageServiceImpl: Local File System storage logic implement karta hai.
 */
@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final Path fileStorageLocation;

    public FileStorageServiceImpl(@Value("${app.upload.dir:./uploads/resumes}") String uploadDir) {
        this.fileStorageLocation = Paths.get(uploadDir).toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (Exception ex) {
            throw new FileStorageException("Could not create directory where uploaded files will be stored.", ex);
        }
    }

    @Override
    public String storeFile(MultipartFile file, Long userId, Long applicationId) {
        // Original filename clean karo
        String originalFileName = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));

        // File extension validation (PDF, DOC, DOCX allowed)
        String extension = "";
        int i = originalFileName.lastIndexOf('.');
        if (i > 0) {
            extension = originalFileName.substring(i).toLowerCase();
        }

        if (!extension.equals(".pdf") && !extension.equals(".doc") && !extension.equals(".docx")) {
            throw new BadRequestException("Invalid file format! Only PDF, DOC, and DOCX resume files are allowed.");
        }

        try {
            // Check invalid characters in path
            if (originalFileName.contains("..")) {
                throw new BadRequestException("Filename contains invalid path sequence: " + originalFileName);
            }

            // Standardize unique filename: resume_user{userId}_app{applicationId}_{timestamp}.ext
            String fileName = String.format("resume_user%d_app%d_%d%s", userId, applicationId, System.currentTimeMillis(), extension);

            // File target location resolution
            Path targetLocation = this.fileStorageLocation.resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            return targetLocation.toString();
        } catch (IOException ex) {
            throw new FileStorageException("Could not store file " + originalFileName + ". Please try again!", ex);
        }
    }

    @Override
    public Resource loadFileAsResource(String filePath) {
        try {
            Path path = Paths.get(filePath).toAbsolutePath().normalize();
            Resource resource = new UrlResource(path.toUri());
            if (resource.exists()) {
                return resource;
            } else {
                throw new ResourceNotFoundException("Resume file not found at path: " + filePath);
            }
        } catch (MalformedURLException ex) {
            throw new ResourceNotFoundException("Resume file path invalid: " + filePath);
        }
    }

    @Override
    public void deleteFile(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return;
        }
        try {
            Path path = Paths.get(filePath).toAbsolutePath().normalize();
            Files.deleteIfExists(path);
        } catch (IOException ex) {
            System.err.println("Could not delete resume file: " + filePath);
        }
    }
}
