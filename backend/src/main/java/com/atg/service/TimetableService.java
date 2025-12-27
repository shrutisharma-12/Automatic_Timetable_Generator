package com.atg.service;

import com.atg.dto.TimetableDTO;
import com.atg.dto.TimetableGenerationRequest;
import com.atg.entity.*;
import com.atg.exception.ResourceNotFoundException;
import com.atg.exception.TimetableConflictException;
import com.atg.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TimetableService {

    private final TimetableRepository timetableRepository;
    private final SchoolClassRepository schoolClassRepository;
    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;
    private final RoomRepository roomRepository;

    public List<TimetableDTO> getAllTimetables() {
        return timetableRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TimetableDTO> getTimetableByClassId(Long classId) {
        return timetableRepository.findBySchoolClassClassId(classId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TimetableDTO> getTimetableByTeacherId(Long teacherId) {
        return timetableRepository.findByTeacherTeacherId(teacherId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TimetableDTO> getTimetableByRoomId(Long roomId) {
        return timetableRepository.findByRoomRoomId(roomId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public TimetableDTO createTimetableEntry(TimetableDTO timetableDTO) {
        // Validate no conflicts
        validateNoConflicts(timetableDTO);

        SchoolClass schoolClass = schoolClassRepository.findById(timetableDTO.getClassId())
                .orElseThrow(() -> new ResourceNotFoundException("Class not found"));
        Subject subject = subjectRepository.findById(timetableDTO.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));
        Teacher teacher = teacherRepository.findById(timetableDTO.getTeacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found"));
        Room room = roomRepository.findById(timetableDTO.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));

        Timetable timetable = Timetable.builder()
                .schoolClass(schoolClass)
                .subject(subject)
                .teacher(teacher)
                .room(room)
                .day(timetableDTO.getDay())
                .startTime(timetableDTO.getStartTime())
                .endTime(timetableDTO.getEndTime())
                .semester(timetableDTO.getSemester())
                .year(timetableDTO.getYear())
                .build();

        Timetable saved = timetableRepository.save(timetable);
        return convertToDTO(saved);
    }

    @Transactional
    public TimetableDTO updateTimetableEntry(Long id, TimetableDTO timetableDTO) {
        Timetable timetable = timetableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found"));

        // Validate no conflicts (excluding current entry)
        validateNoConflicts(timetableDTO, id);

        SchoolClass schoolClass = schoolClassRepository.findById(timetableDTO.getClassId())
                .orElseThrow(() -> new ResourceNotFoundException("Class not found"));
        Subject subject = subjectRepository.findById(timetableDTO.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));
        Teacher teacher = teacherRepository.findById(timetableDTO.getTeacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found"));
        Room room = roomRepository.findById(timetableDTO.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));

        timetable.setSchoolClass(schoolClass);
        timetable.setSubject(subject);
        timetable.setTeacher(teacher);
        timetable.setRoom(room);
        timetable.setDay(timetableDTO.getDay());
        timetable.setStartTime(timetableDTO.getStartTime());
        timetable.setEndTime(timetableDTO.getEndTime());
        timetable.setSemester(timetableDTO.getSemester());
        timetable.setYear(timetableDTO.getYear());

        Timetable updated = timetableRepository.save(timetable);
        return convertToDTO(updated);
    }

    public void deleteTimetableEntry(Long id) {
        if (!timetableRepository.existsById(id)) {
            throw new ResourceNotFoundException("Timetable entry not found");
        }
        timetableRepository.deleteById(id);
    }

    @Transactional
    public void deleteTimetableByClassId(Long classId) {
        // Verify class exists
        if (!schoolClassRepository.existsById(classId)) {
            throw new ResourceNotFoundException("Class not found with id: " + classId);
        }
        List<Timetable> timetables = timetableRepository.findBySchoolClassClassId(classId);
        timetableRepository.deleteAll(timetables);
        log.info("Deleted {} timetable entries for class {}", timetables.size(), classId);
    }

    @Transactional
    public void deleteTimetableByTeacherId(Long teacherId) {
        // Verify teacher exists
        if (!teacherRepository.existsById(teacherId)) {
            throw new ResourceNotFoundException("Teacher not found with id: " + teacherId);
        }
        List<Timetable> timetables = timetableRepository.findByTeacherTeacherId(teacherId);
        timetableRepository.deleteAll(timetables);
        log.info("Deleted {} timetable entries for teacher {}", timetables.size(), teacherId);
    }

    @Transactional
    public void deleteAllTimetables() {
        long count = timetableRepository.count();
        timetableRepository.deleteAll();
        log.info("Deleted all {} timetable entries", count);
    }

    @Transactional
    public List<TimetableDTO> generateTimetable(TimetableGenerationRequest request) {
        log.info("Starting timetable generation for classes: {}", request.getClassIds());

        // Delete existing timetables for these classes
        for (Long classId : request.getClassIds()) {
            timetableRepository.deleteBySchoolClassClassId(classId);
        }

        List<Timetable> generatedTimetables = new ArrayList<>();
        List<SchoolClass> classes = schoolClassRepository.findAllById(request.getClassIds());
        List<Subject> allSubjects = subjectRepository.findAll();
        List<Teacher> allTeachers = teacherRepository.findAll();
        List<Room> allRooms = roomRepository.findAll();

        // Parse time constraints
        LocalTime startTime = LocalTime.parse(request.getStartTime());
        LocalTime endTime = LocalTime.parse(request.getEndTime());
        int periodDuration = request.getPeriodDuration();
        List<String> workingDays = request.getWorkingDays();

        // Generate time slots
        List<LocalTime> timeSlots = generateTimeSlots(startTime, endTime, periodDuration);

        // For each class, generate timetable
        for (SchoolClass schoolClass : classes) {
            Map<Subject, Integer> subjectHoursMap = new HashMap<>();
            for (Subject subject : allSubjects) {
                subjectHoursMap.put(subject, 0);
            }

            // Distribute subjects across days and time slots
            for (String day : workingDays) {
                for (LocalTime slotStart : timeSlots) {
                    LocalTime slotEnd = slotStart.plusMinutes(periodDuration);

                    // Find a subject that hasn't met its weekly hours
                    Subject assignedSubject = findSubjectToAssign(allSubjects, subjectHoursMap);
                    if (assignedSubject == null) continue;

                    // Find an available teacher who can teach this subject
                    Teacher assignedTeacher = findAvailableTeacher(
                            allTeachers, assignedSubject, day, slotStart, generatedTimetables);
                    if (assignedTeacher == null) continue;

                    // Find an available room
                    Room assignedRoom = findAvailableRoom(
                            allRooms, day, slotStart, generatedTimetables);
                    if (assignedRoom == null) continue;

                    // Check if class is available
                    if (isClassAvailable(schoolClass, day, slotStart, generatedTimetables)) {
                        Timetable timetable = Timetable.builder()
                                .schoolClass(schoolClass)
                                .subject(assignedSubject)
                                .teacher(assignedTeacher)
                                .room(assignedRoom)
                                .day(day)
                                .startTime(slotStart)
                                .endTime(slotEnd)
                                .semester(request.getSemester())
                                .year(request.getYear())
                                .build();

                        generatedTimetables.add(timetable);
                        subjectHoursMap.put(assignedSubject,
                                subjectHoursMap.get(assignedSubject) + 1);
                    }
                }
            }
        }

        // Save all generated timetables
        List<Timetable> savedTimetables = timetableRepository.saveAll(generatedTimetables);
        log.info("Generated {} timetable entries", savedTimetables.size());

        return savedTimetables.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private List<LocalTime> generateTimeSlots(LocalTime start, LocalTime end, int durationMinutes) {
        List<LocalTime> slots = new ArrayList<>();
        LocalTime current = start;
        while (current.plusMinutes(durationMinutes).isBefore(end) ||
                current.plusMinutes(durationMinutes).equals(end)) {
            slots.add(current);
            current = current.plusMinutes(durationMinutes);
        }
        return slots;
    }

    private Subject findSubjectToAssign(List<Subject> subjects,
                                        Map<Subject, Integer> subjectHoursMap) {
        for (Subject subject : subjects) {
            if (subjectHoursMap.get(subject) < subject.getHoursPerWeek()) {
                return subject;
            }
        }
        return null;
    }

    private Teacher findAvailableTeacher(List<Teacher> teachers, Subject subject,
                                         String day, LocalTime startTime,
                                         List<Timetable> existingTimetables) {
        for (Teacher teacher : teachers) {
            // Check if teacher teaches this subject
            if (teacher.getSubjects().contains(subject)) {
                // Check if teacher is available at this time
                boolean isAvailable = existingTimetables.stream()
                        .noneMatch(t -> t.getTeacher().equals(teacher) &&
                                t.getDay().equals(day) &&
                                t.getStartTime().equals(startTime));
                if (isAvailable) {
                    return teacher;
                }
            }
        }
        return null;
    }

    private Room findAvailableRoom(List<Room> rooms, String day, LocalTime startTime,
                                   List<Timetable> existingTimetables) {
        for (Room room : rooms) {
            boolean isAvailable = existingTimetables.stream()
                    .noneMatch(t -> t.getRoom().equals(room) &&
                            t.getDay().equals(day) &&
                            t.getStartTime().equals(startTime));
            if (isAvailable) {
                return room;
            }
        }
        return null;
    }

    private boolean isClassAvailable(SchoolClass schoolClass, String day, LocalTime startTime,
                                     List<Timetable> existingTimetables) {
        return existingTimetables.stream()
                .noneMatch(t -> t.getSchoolClass().equals(schoolClass) &&
                        t.getDay().equals(day) &&
                        t.getStartTime().equals(startTime));
    }

    private void validateNoConflicts(TimetableDTO dto) {
        validateNoConflicts(dto, null);
    }

    private void validateNoConflicts(TimetableDTO dto, Long excludeId) {
        // Check teacher conflict
        List<Timetable> teacherConflicts = timetableRepository.findConflictingTeacherSlots(
                dto.getTeacherId(), dto.getDay(), dto.getStartTime());
        if (excludeId != null) {
            teacherConflicts = teacherConflicts.stream()
                    .filter(t -> !t.getTimetableId().equals(excludeId))
                    .collect(Collectors.toList());
        }
        if (!teacherConflicts.isEmpty()) {
            throw new TimetableConflictException("Teacher is already assigned at this time");
        }

        // Check room conflict
        List<Timetable> roomConflicts = timetableRepository.findConflictingRoomSlots(
                dto.getRoomId(), dto.getDay(), dto.getStartTime());
        if (excludeId != null) {
            roomConflicts = roomConflicts.stream()
                    .filter(t -> !t.getTimetableId().equals(excludeId))
                    .collect(Collectors.toList());
        }
        if (!roomConflicts.isEmpty()) {
            throw new TimetableConflictException("Room is already occupied at this time");
        }

        // Check class conflict
        List<Timetable> classConflicts = timetableRepository.findConflictingClassSlots(
                dto.getClassId(), dto.getDay(), dto.getStartTime());
        if (excludeId != null) {
            classConflicts = classConflicts.stream()
                    .filter(t -> !t.getTimetableId().equals(excludeId))
                    .collect(Collectors.toList());
        }
        if (!classConflicts.isEmpty()) {
            throw new TimetableConflictException("Class already has a session at this time");
        }
    }

    private TimetableDTO convertToDTO(Timetable timetable) {
        TimetableDTO dto = new TimetableDTO();
        dto.setTimetableId(timetable.getTimetableId());
        dto.setClassId(timetable.getSchoolClass().getClassId());
        dto.setSubjectId(timetable.getSubject().getSubjectId());
        dto.setTeacherId(timetable.getTeacher().getTeacherId());
        dto.setRoomId(timetable.getRoom().getRoomId());
        dto.setDay(timetable.getDay());
        dto.setStartTime(timetable.getStartTime());
        dto.setEndTime(timetable.getEndTime());
        dto.setSemester(timetable.getSemester());
        dto.setYear(timetable.getYear());

        // Additional display fields
        dto.setClassName(timetable.getSchoolClass().getName());
        dto.setSubjectName(timetable.getSubject().getName());
        dto.setTeacherName(timetable.getTeacher().getName());
        dto.setRoomName(timetable.getRoom().getName());

        return dto;
    }
}
