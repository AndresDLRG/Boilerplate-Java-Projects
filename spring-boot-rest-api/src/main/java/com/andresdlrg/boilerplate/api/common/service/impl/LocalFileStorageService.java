package com.andresdlrg.boilerplate.api.common.service.impl;

import com.andresdlrg.boilerplate.api.common.exception.FileStorageException;
import com.andresdlrg.boilerplate.api.common.service.FileStorageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Local file system implementation of FileStorageService.
 * Stores files in the local file system with organized directory structure.
 * 
 * Directory structure: {baseUploadPath}/{category}/{year}/{month}/
 * File naming: {timestamp}_{originalName}
 * 
 * @author Andres De La Rosa
 */
@Slf4j
@Service
public class LocalFileStorageService implements FileStorageService {
    
    private final String baseUploadPath;
    private final Map<String, Set<String>> allowedFileTypes;
    private final Map<String, Long> maxFileSizes;
    
    public LocalFileStorageService(@Value("${app.file-storage.base-path:uploads}") String baseUploadPath) {
        this.baseUploadPath = baseUploadPath;
        
        // Configure allowed file types per category
        this.allowedFileTypes = Map.of(
            "author-photos", Set.of("jpg", "jpeg", "png", "webp"),
            "book-covers", Set.of("jpg", "jpeg", "png", "webp"),
            "documents", Set.of("pdf", "doc", "docx")
        );
        
        // Configure max file sizes per category (in bytes)
        this.maxFileSizes = Map.of(
            "author-photos", 5_000_000L, // 5MB
            "book-covers", 10_000_000L,  // 10MB
            "documents", 50_000_000L     // 50MB
        );
        
        initializeStorageDirectories();
    }
    
    @Override
    public String store(MultipartFile file, String category) {
        String originalFilename = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = timestamp + "_" + removeExtension(originalFilename);
        
        return store(file, category, filename);
    }
    
    @Override
    public String store(MultipartFile file, String category, String filename) {
        validateFile(file, category);
        
        try {
            String originalFilename = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
            String fileExtension = getFileExtension(originalFilename);
            String fullFilename = filename + "." + fileExtension;
            
            // Create category directory structure: category/year/month/
            LocalDateTime now = LocalDateTime.now();
            Path categoryPath = Paths.get(baseUploadPath, category, 
                String.valueOf(now.getYear()), 
                String.format("%02d", now.getMonthValue()));
            
            Files.createDirectories(categoryPath);
            
            // Store the file
            Path targetLocation = categoryPath.resolve(fullFilename);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
            
            String relativePath = Paths.get(baseUploadPath).relativize(targetLocation).toString();
            log.info("File stored successfully: {}", relativePath);
            
            return relativePath.replace("\\", "/"); // Normalize path separators
            
        } catch (IOException ex) {
            log.error("Failed to store file: {}", filename, ex);
            throw new FileStorageException("Failed to store file: " + filename, ex);
        }
    }
    
    @Override
    public Optional<byte[]> retrieve(String fileUrl) {
        try {
            Path filePath = Paths.get(baseUploadPath).resolve(fileUrl);
            if (Files.exists(filePath)) {
                return Optional.of(Files.readAllBytes(filePath));
            }
            return Optional.empty();
        } catch (IOException ex) {
            log.error("Failed to retrieve file: {}", fileUrl, ex);
            return Optional.empty();
        }
    }
    
    @Override
    public boolean delete(String fileUrl) {
        try {
            Path filePath = Paths.get(baseUploadPath).resolve(fileUrl);
            boolean deleted = Files.deleteIfExists(filePath);
            if (deleted) {
                log.info("File deleted successfully: {}", fileUrl);
            }
            return deleted;
        } catch (IOException ex) {
            log.error("Failed to delete file: {}", fileUrl, ex);
            return false;
        }
    }
    
    @Override
    public boolean exists(String fileUrl) {
        Path filePath = Paths.get(baseUploadPath).resolve(fileUrl);
        return Files.exists(filePath);
    }
    
    @Override
    public Optional<Long> getFileSize(String fileUrl) {
        try {
            Path filePath = Paths.get(baseUploadPath).resolve(fileUrl);
            if (Files.exists(filePath)) {
                return Optional.of(Files.size(filePath));
            }
            return Optional.empty();
        } catch (IOException ex) {
            log.error("Failed to get file size: {}", fileUrl, ex);
            return Optional.empty();
        }
    }
    
    @Override
    public boolean isValidFileType(MultipartFile file, String category) {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            return false;
        }
        
        String fileExtension = getFileExtension(originalFilename).toLowerCase();
        Set<String> allowedTypes = allowedFileTypes.get(category);
        
        return allowedTypes != null && allowedTypes.contains(fileExtension);
    }
    
    @Override
    public long getMaxFileSize(String category) {
        return maxFileSizes.getOrDefault(category, 10_000_000L); // Default 10MB
    }
    
    private void validateFile(MultipartFile file, String category) {
        if (file.isEmpty()) {
            throw new FileStorageException("Cannot store empty file");
        }
        
        if (!isValidFileType(file, category)) {
            throw new FileStorageException("File type not allowed for category: " + category);
        }
        
        if (file.getSize() > getMaxFileSize(category)) {
            throw new FileStorageException("File size exceeds maximum allowed size for category: " + category);
        }
        
        String filename = file.getOriginalFilename();
        if (filename == null || filename.contains("..")) {
            throw new FileStorageException("Invalid filename: " + filename);
        }
    }
    
    private void initializeStorageDirectories() {
        try {
            Path uploadPath = Paths.get(baseUploadPath);
            Files.createDirectories(uploadPath);
            log.info("Storage directory initialized: {}", uploadPath.toAbsolutePath());
        } catch (IOException ex) {
            throw new FileStorageException("Failed to initialize storage directories", ex);
        }
    }
    
    private String getFileExtension(String filename) {
        return filename.substring(filename.lastIndexOf(".") + 1);
    }
    
    private String removeExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf(".");
        return lastDotIndex > 0 ? filename.substring(0, lastDotIndex) : filename;
    }
}
