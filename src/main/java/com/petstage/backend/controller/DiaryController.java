package com.petstage.backend.controller;

import com.petstage.backend.dto.diary.DiaryEntryCreateRequest;
import com.petstage.backend.dto.diary.DiaryEntryResponse;
import com.petstage.backend.dto.diary.DiaryEntryUpdateRequest;
import com.petstage.backend.dto.diary.DiaryCalendarResponse;
import com.petstage.backend.service.DiaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/diary")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DiaryController {

    private final DiaryService diaryService;

    /**
     * 다이어리 캘린더 조회 (월별)
     */
    @GetMapping("/calendar/{petId}")
    public ResponseEntity<DiaryCalendarResponse> getDiaryCalendar(
            @PathVariable Long petId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate yearMonth) {
        DiaryCalendarResponse response = diaryService.getDiaryCalendar(petId, yearMonth);
        return ResponseEntity.ok(response);
    }

    /**
     * 특정 날짜의 다이어리 엔트리 조회
     */
    @GetMapping("/entries/{petId}")
    public ResponseEntity<List<DiaryEntryResponse>> getDiaryEntriesByDate(
            @PathVariable Long petId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<DiaryEntryResponse> entries = diaryService.getDiaryEntriesByDate(petId, date);
        return ResponseEntity.ok(entries);
    }

    /**
     * 다이어리 엔트리 목록 조회 (페이징)
     */
    @GetMapping("/entries/{petId}/list")
    public ResponseEntity<List<DiaryEntryResponse>> getDiaryEntries(
            @PathVariable Long petId,
            @RequestParam(required = false) String type,
            @PageableDefault(size = 20, sort = "entryDate", direction = Sort.Direction.DESC) Pageable pageable) {
        List<DiaryEntryResponse> entries = diaryService.getDiaryEntries(petId, type, pageable);
        return ResponseEntity.ok(entries);
    }

    /**
     * 특정 다이어리 엔트리 조회
     */
    @GetMapping("/entries/{entryId}")
    public ResponseEntity<DiaryEntryResponse> getDiaryEntry(@PathVariable Long entryId) {
        DiaryEntryResponse response = diaryService.getDiaryEntry(entryId);
        return ResponseEntity.ok(response);
    }

    /**
     * 다이어리 엔트리 생성
     */
    @PostMapping("/entries")
    public ResponseEntity<DiaryEntryResponse> createDiaryEntry(@Valid @RequestBody DiaryEntryCreateRequest request) {
        DiaryEntryResponse response = diaryService.createDiaryEntry(request);
        return ResponseEntity.ok(response);
    }

    /**
     * 다이어리 엔트리 수정
     */
    @PutMapping("/entries/{entryId}")
    public ResponseEntity<DiaryEntryResponse> updateDiaryEntry(
            @PathVariable Long entryId,
            @Valid @RequestBody DiaryEntryUpdateRequest request) {
        DiaryEntryResponse response = diaryService.updateDiaryEntry(entryId, request);
        return ResponseEntity.ok(response);
    }

    /**
     * 다이어리 엔트리 삭제
     */
    @DeleteMapping("/entries/{entryId}")
    public ResponseEntity<Void> deleteDiaryEntry(@PathVariable Long entryId) {
        diaryService.deleteDiaryEntry(entryId);
        return ResponseEntity.ok().build();
    }

    /**
     * 건강 기록 생성 (병원 방문, 접종 등)
     */
    @PostMapping("/health-records")
    public ResponseEntity<DiaryEntryResponse> createHealthRecord(@Valid @RequestBody DiaryEntryCreateRequest request) {
        DiaryEntryResponse response = diaryService.createHealthRecord(request);
        return ResponseEntity.ok(response);
    }

    /**
     * 건강 기록 목록 조회
     */
    @GetMapping("/health-records/{petId}")
    public ResponseEntity<List<DiaryEntryResponse>> getHealthRecords(
            @PathVariable Long petId,
            @RequestParam(required = false) String recordType) {
        List<DiaryEntryResponse> records = diaryService.getHealthRecords(petId, recordType);
        return ResponseEntity.ok(records);
    }

    /**
     * 다이어리 통계 조회
     */
    @GetMapping("/statistics/{petId}")
    public ResponseEntity<Object> getDiaryStatistics(
            @PathVariable Long petId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        Object statistics = diaryService.getDiaryStatistics(petId, startDate, endDate);
        return ResponseEntity.ok(statistics);
    }
}
