package com.petstage.backend.controller;

import com.petstage.backend.dto.search.SearchResponse;
import com.petstage.backend.dto.search.SearchResultResponse;
import com.petstage.backend.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SearchController {

    private final SearchService searchService;

    /**
     * 통합 검색
     */
    @GetMapping
    public ResponseEntity<SearchResultResponse> search(
            @RequestParam String query,
            @RequestParam(required = false) String type,
            @PageableDefault(size = 20, sort = "relevance", direction = Sort.Direction.DESC) Pageable pageable) {
        SearchResultResponse response = searchService.search(query, type, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * 사용자 검색
     */
    @GetMapping("/users")
    public ResponseEntity<List<SearchResponse>> searchUsers(
            @RequestParam String query,
            @PageableDefault(size = 20, sort = "relevance", direction = Sort.Direction.DESC) Pageable pageable) {
        List<SearchResponse> users = searchService.searchUsers(query, pageable);
        return ResponseEntity.ok(users);
    }

    /**
     * 반려동물 검색
     */
    @GetMapping("/pets")
    public ResponseEntity<List<SearchResponse>> searchPets(
            @RequestParam String query,
            @RequestParam(required = false) String breed,
            @PageableDefault(size = 20, sort = "relevance", direction = Sort.Direction.DESC) Pageable pageable) {
        List<SearchResponse> pets = searchService.searchPets(query, breed, pageable);
        return ResponseEntity.ok(pets);
    }

    /**
     * 게시물 검색
     */
    @GetMapping("/posts")
    public ResponseEntity<List<SearchResponse>> searchPosts(
            @RequestParam String query,
            @RequestParam(required = false) String hashtag,
            @PageableDefault(size = 20, sort = "relevance", direction = Sort.Direction.DESC) Pageable pageable) {
        List<SearchResponse> posts = searchService.searchPosts(query, hashtag, pageable);
        return ResponseEntity.ok(posts);
    }

    /**
     * 커뮤니티 검색
     */
    @GetMapping("/communities")
    public ResponseEntity<List<SearchResponse>> searchCommunities(
            @RequestParam String query,
            @RequestParam(required = false) String category,
            @PageableDefault(size = 20, sort = "relevance", direction = Sort.Direction.DESC) Pageable pageable) {
        List<SearchResponse> communities = searchService.searchCommunities(query, category, pageable);
        return ResponseEntity.ok(communities);
    }

    /**
     * 해시태그 검색
     */
    @GetMapping("/hashtags")
    public ResponseEntity<List<String>> searchHashtags(@RequestParam String query) {
        List<String> hashtags = searchService.searchHashtags(query);
        return ResponseEntity.ok(hashtags);
    }

    /**
     * 인기 검색어 조회
     */
    @GetMapping("/trending")
    public ResponseEntity<List<String>> getTrendingSearches() {
        List<String> trending = searchService.getTrendingSearches();
        return ResponseEntity.ok(trending);
    }

    /**
     * 최근 검색어 조회
     */
    @GetMapping("/recent")
    public ResponseEntity<List<String>> getRecentSearches() {
        List<String> recent = searchService.getRecentSearches();
        return ResponseEntity.ok(recent);
    }

    /**
     * 검색어 자동완성
     */
    @GetMapping("/suggestions")
    public ResponseEntity<List<String>> getSearchSuggestions(@RequestParam String query) {
        List<String> suggestions = searchService.getSearchSuggestions(query);
        return ResponseEntity.ok(suggestions);
    }

    /**
     * 검색 기록 저장
     */
    @PostMapping("/history")
    public ResponseEntity<Void> saveSearchHistory(@RequestParam String query) {
        searchService.saveSearchHistory(query);
        return ResponseEntity.ok().build();
    }

    /**
     * 검색 기록 삭제
     */
    @DeleteMapping("/history")
    public ResponseEntity<Void> clearSearchHistory() {
        searchService.clearSearchHistory();
        return ResponseEntity.ok().build();
    }
}
