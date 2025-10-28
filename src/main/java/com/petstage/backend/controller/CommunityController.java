package com.petstage.backend.controller;

import com.petstage.backend.dto.community.CommunityCreateRequest;
import com.petstage.backend.dto.community.CommunityResponse;
import com.petstage.backend.dto.community.CommunityUpdateRequest;
import com.petstage.backend.dto.community.CommunityListResponse;
import com.petstage.backend.dto.community.CommunityPostCreateRequest;
import com.petstage.backend.dto.community.CommunityPostResponse;
import com.petstage.backend.service.CommunityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/communities")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CommunityController {

    private final CommunityService communityService;

    /**
     * 커뮤니티 목록 조회 (검색 가능)
     */
    @GetMapping
    public ResponseEntity<CommunityListResponse> getCommunities(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        CommunityListResponse response = communityService.getCommunities(keyword, category, region, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * 특정 커뮤니티 조회
     */
    @GetMapping("/{communityId}")
    public ResponseEntity<CommunityResponse> getCommunity(@PathVariable Long communityId) {
        CommunityResponse response = communityService.getCommunity(communityId);
        return ResponseEntity.ok(response);
    }

    /**
     * 커뮤니티 생성
     */
    @PostMapping
    public ResponseEntity<CommunityResponse> createCommunity(@Valid @RequestBody CommunityCreateRequest request) {
        CommunityResponse response = communityService.createCommunity(request);
        return ResponseEntity.ok(response);
    }

    /**
     * 커뮤니티 수정
     */
    @PutMapping("/{communityId}")
    public ResponseEntity<CommunityResponse> updateCommunity(
            @PathVariable Long communityId,
            @Valid @RequestBody CommunityUpdateRequest request) {
        CommunityResponse response = communityService.updateCommunity(communityId, request);
        return ResponseEntity.ok(response);
    }

    /**
     * 커뮤니티 삭제
     */
    @DeleteMapping("/{communityId}")
    public ResponseEntity<Void> deleteCommunity(@PathVariable Long communityId) {
        communityService.deleteCommunity(communityId);
        return ResponseEntity.ok().build();
    }

    /**
     * 커뮤니티 가입
     */
    @PostMapping("/{communityId}/join")
    public ResponseEntity<Void> joinCommunity(@PathVariable Long communityId) {
        communityService.joinCommunity(communityId);
        return ResponseEntity.ok().build();
    }

    /**
     * 커뮤니티 탈퇴
     */
    @PostMapping("/{communityId}/leave")
    public ResponseEntity<Void> leaveCommunity(@PathVariable Long communityId) {
        communityService.leaveCommunity(communityId);
        return ResponseEntity.ok().build();
    }

    /**
     * 커뮤니티 멤버 목록 조회
     */
    @GetMapping("/{communityId}/members")
    public ResponseEntity<List<Object>> getCommunityMembers(@PathVariable Long communityId) {
        List<Object> members = communityService.getCommunityMembers(communityId);
        return ResponseEntity.ok(members);
    }

    /**
     * 커뮤니티 게시물 목록 조회
     */
    @GetMapping("/{communityId}/posts")
    public ResponseEntity<List<CommunityPostResponse>> getCommunityPosts(
            @PathVariable Long communityId,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        List<CommunityPostResponse> posts = communityService.getCommunityPosts(communityId, pageable);
        return ResponseEntity.ok(posts);
    }

    /**
     * 커뮤니티 게시물 생성
     */
    @PostMapping("/{communityId}/posts")
    public ResponseEntity<CommunityPostResponse> createCommunityPost(
            @PathVariable Long communityId,
            @Valid @RequestBody CommunityPostCreateRequest request) {
        CommunityPostResponse response = communityService.createCommunityPost(communityId, request);
        return ResponseEntity.ok(response);
    }

    /**
     * 커뮤니티 게시물 조회
     */
    @GetMapping("/{communityId}/posts/{postId}")
    public ResponseEntity<CommunityPostResponse> getCommunityPost(
            @PathVariable Long communityId,
            @PathVariable Long postId) {
        CommunityPostResponse response = communityService.getCommunityPost(communityId, postId);
        return ResponseEntity.ok(response);
    }

    /**
     * 커뮤니티 게시물 삭제
     */
    @DeleteMapping("/{communityId}/posts/{postId}")
    public ResponseEntity<Void> deleteCommunityPost(
            @PathVariable Long communityId,
            @PathVariable Long postId) {
        communityService.deleteCommunityPost(communityId, postId);
        return ResponseEntity.ok().build();
    }

    /**
     * 사용자가 가입한 커뮤니티 목록 조회
     */
    @GetMapping("/my-communities")
    public ResponseEntity<List<CommunityResponse>> getMyCommunities() {
        List<CommunityResponse> communities = communityService.getMyCommunities();
        return ResponseEntity.ok(communities);
    }
}
