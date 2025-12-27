package com.atg.service;

import com.atg.dto.SubjectDTO;
import com.atg.entity.Subject;
import com.atg.exception.ResourceNotFoundException;
import com.atg.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public List<SubjectDTO> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public SubjectDTO getSubjectById(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));
        return convertToDTO(subject);
    }

    @Transactional
    public SubjectDTO createSubject(SubjectDTO subjectDTO) {
        Subject subject = Subject.builder()
                .name(subjectDTO.getName())
                .hoursPerWeek(subjectDTO.getHoursPerWeek())
                .code(subjectDTO.getCode())
                .build();

        Subject savedSubject = subjectRepository.save(subject);
        return convertToDTO(savedSubject);
    }

    @Transactional
    public SubjectDTO updateSubject(Long id, SubjectDTO subjectDTO) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));

        subject.setName(subjectDTO.getName());
        subject.setHoursPerWeek(subjectDTO.getHoursPerWeek());
        subject.setCode(subjectDTO.getCode());

        Subject updatedSubject = subjectRepository.save(subject);
        return convertToDTO(updatedSubject);
    }

    public void deleteSubject(Long id) {
        if (!subjectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Subject not found with id: " + id);
        }
        subjectRepository.deleteById(id);
    }

    private SubjectDTO convertToDTO(Subject subject) {
        SubjectDTO dto = new SubjectDTO();
        dto.setSubjectId(subject.getSubjectId());
        dto.setName(subject.getName());
        dto.setHoursPerWeek(subject.getHoursPerWeek());
        dto.setCode(subject.getCode());
        return dto;
    }
}
