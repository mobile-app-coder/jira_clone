package com.coder.jira_clone.controller;

import com.coder.jira_clone.entity.TaskFile;
import com.coder.jira_clone.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<TaskFile> upload(@RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(fileService.upload(file));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<Resource> download(@PathVariable UUID uuid) throws MalformedURLException {
        TaskFile meta = fileService.findByUuid(uuid);
        Path path = fileService.load(uuid);
        Resource resource = new UrlResource(path.toUri());

        String contentType = meta.getFileType() != null
                ? meta.getFileType()
                : MediaType.APPLICATION_OCTET_STREAM_VALUE;

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + meta.getFileName() + "\"")
                .body(resource);
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> delete(@PathVariable UUID uuid) {
        fileService.delete(uuid);
        return ResponseEntity.noContent().build();
    }
}
