package com.petstage.backend.controller;

import com.petstage.backend.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/upload")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FileUploadController {

    private final FileUploadService fileUploadService;

    /**
     * 단일 파일 업로드
     */
    @PostMapping("/single")
    public ResponseEntity<String> uploadSingleFile(@RequestParam("file") MultipartFile file) {
        String fileUrl = fileUploadService.uploadSingleFile(file);
        return ResponseEntity.ok(fileUrl);
    }

    /**
     * 다중 파일 업로드
     */
    @PostMapping("/multiple")
    public ResponseEntity<List<String>> uploadMultipleFiles(@RequestParam("files") List<MultipartFile> files) {
        List<String> fileUrls = fileUploadService.uploadMultipleFiles(files);
        return ResponseEntity.ok(fileUrls);
    }

    /**
     * 이미지 파일 업로드 (썸네일 생성 포함)
     */
    @PostMapping("/image")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file) {
        String imageUrl = fileUploadService.uploadImage(file);
        return ResponseEntity.ok(imageUrl);
    }

    /**
     * 동영상 파일 업로드
     */
    @PostMapping("/video")
    public ResponseEntity<String> uploadVideo(@RequestParam("file") MultipartFile file) {
        String videoUrl = fileUploadService.uploadVideo(file);
        return ResponseEntity.ok(videoUrl);
    }

    /**
     * 파일 삭제
     */
    @DeleteMapping("/{fileUrl}")
    public ResponseEntity<Void> deleteFile(@PathVariable String fileUrl) {
        fileUploadService.deleteFile(fileUrl);
        return ResponseEntity.ok().build();
    }

    /**
     * 파일 정보 조회
     */
    @GetMapping("/info/{fileUrl}")
    public ResponseEntity<Object> getFileInfo(@PathVariable String fileUrl) {
        Object fileInfo = fileUploadService.getFileInfo(fileUrl);
        return ResponseEntity.ok(fileInfo);
    }
}
