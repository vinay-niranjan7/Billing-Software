package com.vinay7.billingsoftwaresb.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.vinay7.billingsoftwaresb.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FileUploadServiceImpl implements FileUploadService {

    private final Cloudinary cloudinary;


    @Override
    public String uploadFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "File cannot be empty"
            );
        }

        try {
            Map uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.asMap(
                            "resource_type", "auto",
                            "folder", "billing-software"
                    )
            );

            return uploadResult.get("secure_url").toString();

        } catch (IOException e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "File upload failed",
                    e
            );
        }
    }

    @Override
    public boolean deleteFile(String imgUrl) {

        if (imgUrl == null || imgUrl.isBlank()) {
            return false;
        }

        try {
            String publicId = extractPublicId(imgUrl);

            Map result = cloudinary.uploader().destroy(
                    publicId,
                    ObjectUtils.asMap("resource_type", "image")
            );

            return "ok".equals(result.get("result"));

        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "File deletion failed",
                    e
            );
        }
    }

    private String extractPublicId(String imgUrl) {

        String[] parts = imgUrl.split("/upload/");

        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid Cloudinary URL");
        }

        String publicId = parts[1];

        // Remove version number
        publicId = publicId.replaceFirst("^v\\d+/", "");

        // Remove file extension
        int lastDot = publicId.lastIndexOf(".");
        if (lastDot != -1) {
            publicId = publicId.substring(0, lastDot);
        }

        return publicId;
    }
}