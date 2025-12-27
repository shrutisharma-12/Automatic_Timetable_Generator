package com.atg.controller;

import com.atg.dto.TimetableDTO;
import com.atg.dto.TimetableGenerationRequest;
import com.atg.service.TimetableService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetable")
@RequiredArgsConstructor
public class TimetableController {

    private final TimetableService timetableService;

    @GetMapping
    public ResponseEntity<List<TimetableDTO>> getAllTimetables() {
        return ResponseEntity.ok(timetableService.getAllTimetables());
    }

    @GetMapping("/class/{classId}")
    public ResponseEntity<List<TimetableDTO>> getTimetableByClass(@PathVariable Long classId) {
        return ResponseEntity.ok(timetableService.getTimetableByClassId(classId));
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<TimetableDTO>> getTimetableByTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(timetableService.getTimetableByTeacherId(teacherId));
    }

    @GetMapping("/room/{roomId}")
    public ResponseEntity<List<TimetableDTO>> getTimetableByRoom(@PathVariable Long roomId) {
        return ResponseEntity.ok(timetableService.getTimetableByRoomId(roomId));
    }

    @PostMapping
    public ResponseEntity<TimetableDTO> createTimetableEntry(
            @Valid @RequestBody TimetableDTO timetableDTO) {
        TimetableDTO created = timetableService.createTimetableEntry(timetableDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/generate")
    public ResponseEntity<List<TimetableDTO>> generateTimetable(
            @Valid @RequestBody TimetableGenerationRequest request) {
        List<TimetableDTO> generated = timetableService.generateTimetable(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(generated);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TimetableDTO> updateTimetableEntry(
            @PathVariable Long id,
            @Valid @RequestBody TimetableDTO timetableDTO) {
        return ResponseEntity.ok(timetableService.updateTimetableEntry(id, timetableDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTimetableEntry(@PathVariable Long id) {
        timetableService.deleteTimetableEntry(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/class/{classId}")
    public ResponseEntity<Void> deleteTimetableByClass(@PathVariable Long classId) {
        timetableService.deleteTimetableByClassId(classId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/teacher/{teacherId}")
    public ResponseEntity<Void> deleteTimetableByTeacher(@PathVariable Long teacherId) {
        timetableService.deleteTimetableByTeacherId(teacherId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllTimetables() {
        timetableService.deleteAllTimetables();
        return ResponseEntity.noContent().build();
    }
}
