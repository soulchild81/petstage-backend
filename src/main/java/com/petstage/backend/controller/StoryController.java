package com.petstage.backend.controller;

import com.petstage.backend.dto.story.StoryCreateRequest;
import com.petstage.backend.dto.story.StoryResponse;
import com.petstage.backend.dto.story.StoryListResponse;
import com.petstage.backend.service.StoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/stories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class StoryController {

    private final StoryService storyService;

    /**
     * 스토리 목록 조회 (팔로우한 사용자들의 스토리)
     */
    @GetMapping
    public ResponseEntity<StoryListResponse> getStories(
            @RequestParam(required = false) Long userId,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        StoryListResponse response = storyService.getStories(userId, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * 특정 스토리 조회
     */
    @GetMapping("/{storyId}")
    public ResponseEntity<StoryResponse> getStory(@PathVariable Long storyId) {
        StoryResponse response = storyService.getStory(storyId);
        return ResponseEntity.ok(response);
    }

    /**
     * 스토리 생성
     */
    @PostMapping
    public ResponseEntity<StoryResponse> createStory(@Valid @RequestBody StoryCreateRequest request) {
        StoryResponse response = storyService.createStory(request);
        return ResponseEntity.ok(response);
    }

    /**
     * 스토리 삭제
     */
    @DeleteMapping("/{storyId}")
    public ResponseEntity<Void> deleteStory(@PathVariable Long storyId) {
        storyService.deleteStory(storyId);
        return ResponseEntity.ok().build();
    }

    /**
     * 스토리 미디어 업로드
     */
    @PostMapping("/{storyId}/media")
    public ResponseEntity<String> uploadStoryMedia(
            @PathVariable Long storyId,
            @RequestParam("file") MultipartFile file) {
        String mediaUrl = storyService.uploadStoryMedia(storyId, file);
        return ResponseEntity.ok(mediaUrl);
    }

    /**
     * 스토리 조회 기록 추가
     */
    @PostMapping("/{storyId}/view")
    public ResponseEntity<Void> viewStory(@PathVariable Long storyId) {
        storyService.viewStory(storyId);
        return ResponseEntity.ok().build();
    }

    /**
     * 사용자의 스토리 목록 조회
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<StoryResponse>> getUserStories(@PathVariable Long userId) {
        List<StoryResponse> stories = storyService.getUserStories(userId);
        return ResponseEntity.ok(stories);
    }

    /**
     * 만료된 스토리 정리 (스케줄러용)
     */
    @PostMapping("/cleanup")
    public ResponseEntity<Void> cleanupExpiredStories() {
        storyService.cleanupExpiredStories();
        return ResponseEntity.ok().build();
    }
}
