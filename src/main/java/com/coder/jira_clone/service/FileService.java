package com.coder.jira_clone.service;

import com.coder.jira_clone.entity.TaskFile;
import com.coder.jira_clone.repository.FileRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class FileService {
    final private FileRepository fileRepository;
    @Value("${app.files.base-path}")
    private String uploadDir;




    public TaskFile upload(MultipartFile file) {
        if (file == null || file.isEmpty()) throw new IllegalArgumentException("File is empty");

        String original = StringUtils.cleanPath(
                file.getOriginalFilename() == null ? "file" : file.getOriginalFilename());

        String ext = "";

        int dot = original.lastIndexOf('.');
        Path root = Path.of(uploadDir).toAbsolutePath().normalize();


        if (dot > 0 && dot < original.length() - 1) ext = original.substring(dot);

        UUID uuid = UUID.randomUUID();

        String key = uuid.toString().replace("-", "") + ext; // storageKey
        String subDir = key.substring(0, 2); // shard to avoid huge single folder
        Path dir = root.resolve(subDir);
        Path target = dir.resolve(key).normalize();

        try {
            Files.createDirectories(dir);

            if (!target.toAbsolutePath().startsWith(root)) {
                throw new SecurityException("Invalid path");
            }

            try (InputStream in = file.getInputStream()) {
                Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
            }

            TaskFile meta = new TaskFile();
            meta.setFileName(original);
            meta.setFileType(file.getContentType());
            meta.setSize(file.getSize());
            meta.setUuid(uuid);
            meta.setStoragePath(subDir + "/" + key);

            return meta;

        } catch (Exception e) {
            throw new IllegalStateException("Could not store file: " + original, e);
        }
    }


    public TaskFile save(TaskFile meta) {
        return fileRepository.save(meta);
    }

    @Transactional(readOnly = true)
    public TaskFile findByUuid(UUID uuid) {
        return fileRepository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("File not found: " + uuid));
    }

    @Transactional(readOnly = true)
    public Path load(UUID uuid) {
        TaskFile meta = findByUuid(uuid);
        Path root = Path.of(uploadDir).toAbsolutePath().normalize();
        Path file = root.resolve(meta.getStoragePath()).normalize();

        if (!file.startsWith(root) || !Files.exists(file)) {
            throw new EntityNotFoundException("File not found on disk: " + uuid);
        }
        return file;
    }

    public void delete(UUID uuid) {
        TaskFile meta = findByUuid(uuid);
        Path root = Path.of(uploadDir).toAbsolutePath().normalize();
        Path file = root.resolve(meta.getStoragePath()).normalize();

        try {
            if (file.startsWith(root)) {
                Files.deleteIfExists(file);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not delete file: " + uuid, e);
        }

        fileRepository.delete(meta);
    }
}
