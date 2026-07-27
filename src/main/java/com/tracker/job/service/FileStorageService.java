package com.tracker.job.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

/**
 * FileStorageService: Resume files upload, download, and delete operations interface.
 */
public interface FileStorageService {

    // File upload handle karke saved file path return karta hai
    String storeFile(MultipartFile file, Long userId, Long applicationId);

    // File path se Resource (download/view ke liye) load karta hai
    Resource loadFileAsResource(String filePath);

    // Disk se resume file delete karta hai
    void deleteFile(String filePath);
}
