package com.petstage.backend.controller;

import com.petstage.backend.dto.user.UserProfileRequest;
import com.petstage.backend.dto.user.UserProfileResponse;
import com.petstage.backend.dto.pet.PetProfileRequest;
import com.petstage.backend.dto.pet.PetProfileResponse;
import com.petstage.backend.service.UserService;
import com.petstage.backend.service.PetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;
    private final PetService petService;

    /**
     * 사용자 프로필 조회
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserProfileResponse> getUserProfile(@PathVariable Long userId) {
        UserProfileResponse response = userService.getUserProfile(userId);
        return ResponseEntity.ok(response);
    }

    /**
     * 사용자 프로필 수정
     */
    @PutMapping("/{userId}")
    public ResponseEntity<UserProfileResponse> updateUserProfile(
            @PathVariable Long userId,
            @Valid @RequestBody UserProfileRequest request) {
        UserProfileResponse response = userService.updateUserProfile(userId, request);
        return ResponseEntity.ok(response);
    }

    /**
     * 사용자 프로필 이미지 업로드
     */
    @PostMapping("/{userId}/profile-image")
    public ResponseEntity<String> uploadProfileImage(
            @PathVariable Long userId,
            @RequestParam("file") MultipartFile file) {
        String imageUrl = userService.uploadProfileImage(userId, file);
        return ResponseEntity.ok(imageUrl);
    }

    /**
     * 사용자의 반려동물 목록 조회
     */
    @GetMapping("/{userId}/pets")
    public ResponseEntity<List<PetProfileResponse>> getUserPets(@PathVariable Long userId) {
        List<PetProfileResponse> pets = petService.getUserPets(userId);
        return ResponseEntity.ok(pets);
    }

    /**
     * 반려동물 프로필 생성
     */
    @PostMapping("/{userId}/pets")
    public ResponseEntity<PetProfileResponse> createPetProfile(
            @PathVariable Long userId,
            @Valid @RequestBody PetProfileRequest request) {
        PetProfileResponse response = petService.createPetProfile(userId, request);
        return ResponseEntity.ok(response);
    }

    /**
     * 반려동물 프로필 수정
     */
    @PutMapping("/{userId}/pets/{petId}")
    public ResponseEntity<PetProfileResponse> updatePetProfile(
            @PathVariable Long userId,
            @PathVariable Long petId,
            @Valid @RequestBody PetProfileRequest request) {
        PetProfileResponse response = petService.updatePetProfile(userId, petId, request);
        return ResponseEntity.ok(response);
    }

    /**
     * 반려동물 프로필 이미지 업로드
     */
    @PostMapping("/{userId}/pets/{petId}/profile-image")
    public ResponseEntity<String> uploadPetProfileImage(
            @PathVariable Long userId,
            @PathVariable Long petId,
            @RequestParam("file") MultipartFile file) {
        String imageUrl = petService.uploadPetProfileImage(userId, petId, file);
        return ResponseEntity.ok(imageUrl);
    }

    /**
     * 반려동물 프로필 삭제
     */
    @DeleteMapping("/{userId}/pets/{petId}")
    public ResponseEntity<Void> deletePetProfile(
            @PathVariable Long userId,
            @PathVariable Long petId) {
        petService.deletePetProfile(userId, petId);
        return ResponseEntity.ok().build();
    }
}
