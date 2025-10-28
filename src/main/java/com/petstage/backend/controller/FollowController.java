package com.petstage.backend.controller;

import com.petstage.backend.dto.follow.FollowResponse;
import com.petstage.backend.dto.follow.FollowListResponse;
import com.petstage.backend.service.FollowService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/follow")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FollowController {

    private final FollowService followService;

    /**
     * 팔로우/언팔로우 토글
     */
    @PostMapping("/{targetUserId}")
    public ResponseEntity<Void> toggleFollow(@PathVariable Long targetUserId) {
        followService.toggleFollow(targetUserId);
        return ResponseEntity.ok().build();
    }

    /**
     * 팔로워 목록 조회
     */
    @GetMapping("/followers/{userId}")
    public ResponseEntity<FollowListResponse> getFollowers(
            @PathVariable Long userId,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        FollowListResponse response = followService.getFollowers(userId, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * 팔로잉 목록 조회
     */
    @GetMapping("/following/{userId}")
    public ResponseEntity<FollowListResponse> getFollowing(
            @PathVariable Long userId,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        FollowListResponse response = followService.getFollowing(userId, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * 팔로우 상태 확인
     */
    @GetMapping("/status/{targetUserId}")
    public ResponseEntity<Boolean> getFollowStatus(@PathVariable Long targetUserId) {
        boolean isFollowing = followService.getFollowStatus(targetUserId);
        return ResponseEntity.ok(isFollowing);
    }

    /**
     * 팔로우 추천 목록 조회
     */
    @GetMapping("/recommendations")
    public ResponseEntity<List<FollowResponse>> getFollowRecommendations(
            @RequestParam(defaultValue = "10") int limit) {
        List<FollowResponse> recommendations = followService.getFollowRecommendations(limit);
        return ResponseEntity.ok(recommendations);
    }

    /**
     * 사용자 팔로우 통계 조회
     */
    @GetMapping("/statistics/{userId}")
    public ResponseEntity<Object> getFollowStatistics(@PathVariable Long userId) {
        Object statistics = followService.getFollowStatistics(userId);
        return ResponseEntity.ok(statistics);
    }

    /**
     * 상호 팔로우 목록 조회
     */
    @GetMapping("/mutual/{userId}")
    public ResponseEntity<List<FollowResponse>> getMutualFollows(@PathVariable Long userId) {
        List<FollowResponse> mutualFollows = followService.getMutualFollows(userId);
        return ResponseEntity.ok(mutualFollows);
    }
}
