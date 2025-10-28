package com.petstage.backend.controller;

import com.petstage.backend.dto.post.PostCreateRequest;
import com.petstage.backend.dto.post.PostResponse;
import com.petstage.backend.dto.post.PostUpdateRequest;
import com.petstage.backend.dto.post.PostListResponse;
import com.petstage.backend.service.PostService;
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
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PostController {

    private final PostService postService;

    /**
     * 피드 목록 조회 (메인 피드)
     */
    @GetMapping
    public ResponseEntity<PostListResponse> getPosts(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long petId,
            @RequestParam(required = false) String lifeStage,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        PostListResponse response = postService.getPosts(userId, petId, lifeStage, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * 특정 게시물 조회
     */
    @GetMapping("/{postId}")
    public ResponseEntity<PostResponse> getPost(@PathVariable Long postId) {
        PostResponse response = postService.getPost(postId);
        return ResponseEntity.ok(response);
    }

    /**
     * 게시물 생성
     */
    @PostMapping
    public ResponseEntity<PostResponse> createPost(@Valid @RequestBody PostCreateRequest request) {
        PostResponse response = postService.createPost(request);
        return ResponseEntity.ok(response);
    }

    /**
     * 게시물 수정
     */
    @PutMapping("/{postId}")
    public ResponseEntity<PostResponse> updatePost(
            @PathVariable Long postId,
            @Valid @RequestBody PostUpdateRequest request) {
        PostResponse response = postService.updatePost(postId, request);
        return ResponseEntity.ok(response);
    }

    /**
     * 게시물 삭제
     */
    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> deletePost(@PathVariable Long postId) {
        postService.deletePost(postId);
        return ResponseEntity.ok().build();
    }

    /**
     * 게시물 이미지/동영상 업로드
     */
    @PostMapping("/{postId}/media")
    public ResponseEntity<List<String>> uploadMedia(
            @PathVariable Long postId,
            @RequestParam("files") List<MultipartFile> files) {
        List<String> mediaUrls = postService.uploadMedia(postId, files);
        return ResponseEntity.ok(mediaUrls);
    }

    /**
     * 좋아요 토글
     */
    @PostMapping("/{postId}/like")
    public ResponseEntity<Void> toggleLike(@PathVariable Long postId) {
        postService.toggleLike(postId);
        return ResponseEntity.ok().build();
    }

    /**
     * 댓글 추가
     */
    @PostMapping("/{postId}/comments")
    public ResponseEntity<Void> addComment(
            @PathVariable Long postId,
            @RequestParam String content) {
        postService.addComment(postId, content);
        return ResponseEntity.ok().build();
    }

    /**
     * 댓글 삭제
     */
    @DeleteMapping("/{postId}/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable Long postId,
            @PathVariable Long commentId) {
        postService.deleteComment(postId, commentId);
        return ResponseEntity.ok().build();
    }

    /**
     * 사용자의 게시물 목록 조회
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<PostListResponse> getUserPosts(
            @PathVariable Long userId,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        PostListResponse response = postService.getUserPosts(userId, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * 반려동물의 게시물 목록 조회
     */
    @GetMapping("/pet/{petId}")
    public ResponseEntity<PostListResponse> getPetPosts(
            @PathVariable Long petId,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        PostListResponse response = postService.getPetPosts(petId, pageable);
        return ResponseEntity.ok(response);
    }
}
