package com.atg.service;

import com.atg.dto.TeacherDTO;
import com.atg.entity.Teacher;
import com.atg.entity.Subject;
import com.atg.exception.ResourceNotFoundException;
import com.atg.repository.TeacherRepository;
import com.atg.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;

    public List<TeacherDTO> getAllTeachers() {
        return teacherRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TeacherDTO getTeacherById(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + id));
        return convertToDTO(teacher);
    }

    @Transactional
    public TeacherDTO createTeacher(TeacherDTO teacherDTO) {
        if (teacherRepository.existsByEmail(teacherDTO.getEmail())) {
            throw new RuntimeException("Teacher with email already exists: " + teacherDTO.getEmail());
        }

        Teacher teacher = Teacher.builder()
                .name(teacherDTO.getName())
                .email(teacherDTO.getEmail())
                .phone(teacherDTO.getPhone())
                .build();

        if (teacherDTO.getSubjectIds() != null && !teacherDTO.getSubjectIds().isEmpty()) {
            List<Subject> subjects = subjectRepository.findAllById(teacherDTO.getSubjectIds());
            teacher.setSubjects(subjects);
        }

        Teacher savedTeacher = teacherRepository.save(teacher);
        return convertToDTO(savedTeacher);
    }

    @Transactional
    public TeacherDTO updateTeacher(Long id, TeacherDTO teacherDTO) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + id));

        teacher.setName(teacherDTO.getName());
        teacher.setEmail(teacherDTO.getEmail());
        teacher.setPhone(teacherDTO.getPhone());

        if (teacherDTO.getSubjectIds() != null) {
            List<Subject> subjects = subjectRepository.findAllById(teacherDTO.getSubjectIds());
            teacher.setSubjects(subjects);
        }

        Teacher updatedTeacher = teacherRepository.save(teacher);
        return convertToDTO(updatedTeacher);
    }

    public void deleteTeacher(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new ResourceNotFoundException("Teacher not found with id: " + id);
        }
        teacherRepository.deleteById(id);
    }

    private TeacherDTO convertToDTO(Teacher teacher) {
        TeacherDTO dto = new TeacherDTO();
        dto.setTeacherId(teacher.getTeacherId());
        dto.setName(teacher.getName());
        dto.setEmail(teacher.getEmail());
        dto.setPhone(teacher.getPhone());
        if (teacher.getSubjects() != null) {
            dto.setSubjectIds(teacher.getSubjects().stream()
                    .map(Subject::getSubjectId)
                    .collect(Collectors.toList()));
        }
        return dto;
    }
}
