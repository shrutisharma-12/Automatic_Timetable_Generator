package com.atg.controller;

import com.atg.dto.TimetableDTO;
import com.atg.service.ExportService;
import com.atg.service.TimetableService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/export")
@RequiredArgsConstructor
public class ExportController {

    private final TimetableService timetableService;
    private final ExportService exportService;

    @GetMapping("/class/{classId}/pdf")
    public ResponseEntity<byte[]> exportClassTimetablePDF(@PathVariable Long classId) {
        List<TimetableDTO> timetables = timetableService.getTimetableByClassId(classId);
        
        String title = "Class Timetable";
        if (!timetables.isEmpty()) {
            title = "Timetable for " + timetables.get(0).getClassName();
        }
        
        byte[] pdfBytes = exportService.exportToPDF(timetables, title);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "timetable_class_" + classId + ".pdf");
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(pdfBytes);
    }

    @GetMapping("/class/{classId}/csv")
    public ResponseEntity<String> exportClassTimetableCSV(@PathVariable Long classId) {
        List<TimetableDTO> timetables = timetableService.getTimetableByClassId(classId);
        String csv = exportService.exportToCSV(timetables);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("text/csv"));
        headers.setContentDispositionFormData("attachment", "timetable_class_" + classId + ".csv");
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(csv);
    }

    @GetMapping("/teacher/{teacherId}/pdf")
    public ResponseEntity<byte[]> exportTeacherTimetablePDF(@PathVariable Long teacherId) {
        List<TimetableDTO> timetables = timetableService.getTimetableByTeacherId(teacherId);
        
        String title = "Teacher Timetable";
        if (!timetables.isEmpty()) {
            title = "Timetable for " + timetables.get(0).getTeacherName();
        }
        
        byte[] pdfBytes = exportService.exportToPDF(timetables, title);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "timetable_teacher_" + teacherId + ".pdf");
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(pdfBytes);
    }

    @GetMapping("/teacher/{teacherId}/csv")
    public ResponseEntity<String> exportTeacherTimetableCSV(@PathVariable Long teacherId) {
        List<TimetableDTO> timetables = timetableService.getTimetableByTeacherId(teacherId);
        String csv = exportService.exportToCSV(timetables);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("text/csv"));
        headers.setContentDispositionFormData("attachment", "timetable_teacher_" + teacherId + ".csv");
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(csv);
    }
}
