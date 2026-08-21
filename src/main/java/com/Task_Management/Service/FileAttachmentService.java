package com.Task_Management.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Task_Management.Entity.FileAttachment;
import com.Task_Management.Repository.FileAttachmentRepository;
import com.cloudinary.Cloudinary;

@Service
public class FileAttachmentService {

    @Autowired
    private FileAttachmentRepository fileAttachmentRepo;

    @Autowired
    private Cloudinary cloudinary;

    public FileAttachment upload(
            Long issueId,
            MultipartFile file,
            String uploadedBy) {

        validateFile(file);

        try {
            Map<String, Object> uploadOption = new HashMap<>();
            uploadOption.put("resource_type", "auto");

            Map<String, Object> uploadResult =
                    cloudinary.uploader().upload(
                            file.getBytes(),
                            uploadOption
                    );

            FileAttachment attach = new FileAttachment();

            attach.setIssueId(issueId);
            attach.setFileName(file.getOriginalFilename());
            attach.setContentType(file.getContentType());
            attach.setFileSize(file.getSize());

            // Cloudinary returned values
            attach.setStoragePath(
                    uploadResult.get("secure_url").toString()
            );

            attach.setCloudId(
                    uploadResult.get("public_id").toString()
            );

            attach.setUploadedBy(uploadedBy);

            return fileAttachmentRepo.save(attach);

        } catch (Exception e) {
            throw new RuntimeException("upload failed", e);
        }
    }

    public List<FileAttachment> getFileByIssueId(Long issueId) {

        return fileAttachmentRepo.findByIssueId(issueId);
    }

    public FileAttachment getFileById(Long id) {

        return fileAttachmentRepo.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("File not found")
                );
    }

    public void delete(Long id) {

        FileAttachment attachment = getFileById(id);

        try {
            Map<String, Object> options = new HashMap<>();

            options.put("resource_type", "image");

            cloudinary.uploader().destroy(
                    attachment.getCloudId(),
                    options
            );

            fileAttachmentRepo.delete(attachment);

        } catch (Exception e) {
            throw new RuntimeException("delete failed", e);
        }
    }

    private void validateFile(MultipartFile file) {

        if (file.isEmpty()) {
            throw new RuntimeException("File cannot be empty");
        }

        long size = file.getSize();

        if (size > 20L * 1024 * 1024) {
            throw new RuntimeException("Max file size is 20MB");
        }

        List<String> allowedFile = Arrays.asList(
                "image/png",
                "image/jpeg",
                "application/pdf",
                "text/plain"
        );

        if (!allowedFile.contains(file.getContentType())) {
            throw new RuntimeException("Invalid file format");
        }
    }
}