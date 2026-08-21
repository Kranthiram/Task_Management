package com.Task_Management.Cloudinary;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;



@Service
public class LocalStoragePathService {

	private final Path baseDir;
	
	public LocalStoragePathService(org.springframework.core.env.Environment env) {
		
		String dir = env.getProperty("attachment.storage.local.base-dir","/tmp/attachment");
		this.baseDir=Paths.get(dir).toAbsolutePath();
		try {
			Files.createDirectories(baseDir);
		} catch(IOException e) {
			throw new RuntimeException(e);
		}
	}
	
	public String store(MultipartFile file, String folder) {
		String fileName = StringUtils.cleanPath(file.getOriginalFilename());
		String ext="";
		
		int i = fileName.lastIndexOf(".");
		
		if(i>=0) ext = fileName.substring(i);
		String key = folder+"/"+UUID.randomUUID()+ext;
		Path target = baseDir.resolve(key);
		
		try {
			Files.createDirectories(target.getParent());
			Files.copy(file.getInputStream(),target, StandardCopyOption.REPLACE_EXISTING);
			
			return target.toString();
		} catch(IOException ex) {
			throw new RuntimeException("failed to store file", ex);
		}
	}
	
	public byte[] read(String storagePath) {
		try {
			return Files.readAllBytes(Paths.get(storagePath));
		} catch(IOException e) {
			throw new RuntimeException(e);
		}
	}
}
