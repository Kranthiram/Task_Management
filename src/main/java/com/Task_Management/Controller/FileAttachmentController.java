package com.Task_Management.Controller;

import java.io.InputStream;
import java.net.URL;
import java.util.List;

import org.apache.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;

import com.Task_Management.Entity.FileAttachment;
import com.Task_Management.Service.FileAttachmentService;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/attachment")
@RequiredArgsConstructor
public class FileAttachmentController {

	@Autowired
	private FileAttachmentService attachmentService;
	
	@PostMapping("/upload/{issueId}")
	public ResponseEntity<FileAttachment> uploadFile(
	        @PathVariable Long issueId,
	        @RequestParam MultipartFile file,
	        @RequestParam String uploadedBy) {

	    FileAttachment attachment = attachmentService.upload(issueId, file, uploadedBy);
	    return ResponseEntity.ok(attachment);
	}
	
	
	@GetMapping("/issue/{issueId}")
	public ResponseEntity<List<FileAttachment>>getFileByIssueId(@PathVariable Long issueId){
		return ResponseEntity.ok(attachmentService.getFileByIssueId(issueId));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<FileAttachment>getFileById(@PathVariable Long id){
	return ResponseEntity.ok(attachmentService.getFileById(id));
	}
	
	@DeleteMapping("/deleteFile/{id}")
	public ResponseEntity<String>deleteFile(@PathVariable Long id){
		attachmentService.delete(id);
		return ResponseEntity.ok("File deleted successfully");
	}
	
	@GetMapping("/download/{id}")
	public ResponseEntity<Void>download(@PathVariable Long id){
		FileAttachment attachments = attachmentService.getFileById(id);
		return ResponseEntity.status(HttpStatus.FOUND)
							 .header(HttpHeaders.LOCATION,attachments.getStoragePath()).build();
	}

	@GetMapping("/downloadStream/{id}")
	public ResponseEntity<Resource> downloadStreamFile(@PathVariable Long id) throws Exception {

	    FileAttachment attach = attachmentService.getFileById(id);
	    URL url = new URL(attach.getStoragePath());

	    InputStream inputStream = url.openStream();
	    InputStreamResource resource = new InputStreamResource(inputStream);
	    return ResponseEntity.ok()
	            .header(
	                HttpHeaders.CONTENT_LOCATION,
	                "attachment; filename=\"" + attach.getFileName() + "\""
	            )
	            .body(resource);
	}
	
	}


