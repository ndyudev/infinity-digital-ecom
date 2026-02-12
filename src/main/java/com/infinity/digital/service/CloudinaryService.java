package com.infinity.digital.service;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

/**
 * Interface for Cloudinary Storage operations.
 * SOLID Principle: Interface Segregation Principle & Dependency Inversion
 * Principle.
 */
public interface CloudinaryService {

    /**
     * Upload a file to Cloudinary
     * 
     * @param file MultipartFile from request
     * @return Secure URL of the uploaded image
     */
    String uploadFile(MultipartFile file) throws IOException;

    /**
     * Delete a file from Cloudinary by its public ID
     * 
     * @param publicId the public ID of the image on Cloudinary
     */
    void deleteFile(String publicId) throws IOException;

}
