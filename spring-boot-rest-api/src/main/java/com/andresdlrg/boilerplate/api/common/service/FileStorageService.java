package com.andresdlrg.boilerplate.api.common.service;

import com.andresdlrg.boilerplate.api.common.exception.FileStorageException;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

/**
 * File storage service abstraction.
 * Provides a unified interface for different storage implementations (local, cloud, etc.).
 * 
 * This abstraction allows switching between storage providers without changing business logic.
 * 
 * @author Andres De La Rosa
 */
public interface FileStorageService {
    
    /**
     * Stores a file and returns the file URL/path for future access.
     * 
     * @param file the file to store
     * @param category the category/folder for organization (e.g., "author-photos", "book-covers")
     * @return the stored file URL/path
     * @throws FileStorageException if storage fails
     */
    String store(MultipartFile file, String category);
    
    /**
     * Stores a file with a specific filename.
     * 
     * @param file the file to store
     * @param category the category/folder for organization
     * @param filename the desired filename (without extension)
     * @return the stored file URL/path
     * @throws FileStorageException if storage fails
     */
    String store(MultipartFile file, String category, String filename);
    
    /**
     * Retrieves a file by its URL/path.
     * 
     * @param fileUrl the file URL/path
     * @return the file as a byte array, or empty if not found
     */
    Optional<byte[]> retrieve(String fileUrl);
    
    /**
     * Deletes a file by its URL/path.
     * 
     * @param fileUrl the file URL/path to delete
     * @return true if deleted successfully, false if file didn't exist
     */
    boolean delete(String fileUrl);
    
    /**
     * Checks if a file exists.
     * 
     * @param fileUrl the file URL/path to check
     * @return true if the file exists
     */
    boolean exists(String fileUrl);
    
    /**
     * Gets the file size in bytes.
     * 
     * @param fileUrl the file URL/path
     * @return the file size in bytes, or empty if file doesn't exist
     */
    Optional<Long> getFileSize(String fileUrl);
    
    /**
     * Validates if the file type is supported for the given category.
     * 
     * @param file the file to validate
     * @param category the storage category
     * @return true if the file type is supported
     */
    boolean isValidFileType(MultipartFile file, String category);
    
    /**
     * Gets the maximum allowed file size for a category.
     * 
     * @param category the storage category
     * @return maximum file size in bytes
     */
    long getMaxFileSize(String category);
}
