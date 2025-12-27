package com.atg.service;

import com.atg.dto.SchoolClassDTO;
import com.atg.entity.SchoolClass;
import com.atg.exception.ResourceNotFoundException;
import com.atg.repository.SchoolClassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SchoolClassService {

    private final SchoolClassRepository schoolClassRepository;

    public List<SchoolClassDTO> getAllClasses() {
        return schoolClassRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public SchoolClassDTO getClassById(Long id) {
        SchoolClass schoolClass = schoolClassRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Class not found with id: " + id));
        return convertToDTO(schoolClass);
    }

    @Transactional
    public SchoolClassDTO createClass(SchoolClassDTO classDTO) {
        SchoolClass schoolClass = SchoolClass.builder()
                .name(classDTO.getName())
                .studentCount(classDTO.getStudentCount())
                .section(classDTO.getSection())
                .build();

        SchoolClass savedClass = schoolClassRepository.save(schoolClass);
        return convertToDTO(savedClass);
    }

    @Transactional
    public SchoolClassDTO updateClass(Long id, SchoolClassDTO classDTO) {
        SchoolClass schoolClass = schoolClassRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Class not found with id: " + id));

        schoolClass.setName(classDTO.getName());
        schoolClass.setStudentCount(classDTO.getStudentCount());
        schoolClass.setSection(classDTO.getSection());

        SchoolClass updatedClass = schoolClassRepository.save(schoolClass);
        return convertToDTO(updatedClass);
    }

    public void deleteClass(Long id) {
        if (!schoolClassRepository.existsById(id)) {
            throw new ResourceNotFoundException("Class not found with id: " + id);
        }
        schoolClassRepository.deleteById(id);
    }

    private SchoolClassDTO convertToDTO(SchoolClass schoolClass) {
        SchoolClassDTO dto = new SchoolClassDTO();
        dto.setClassId(schoolClass.getClassId());
        dto.setName(schoolClass.getName());
        dto.setStudentCount(schoolClass.getStudentCount());
        dto.setSection(schoolClass.getSection());
        return dto;
    }
}
