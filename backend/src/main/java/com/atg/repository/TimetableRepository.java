package com.atg.repository;

import com.atg.entity.Timetable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

@Repository
public interface TimetableRepository extends JpaRepository<Timetable, Long> {
    
    List<Timetable> findBySchoolClassClassId(Long classId);
    
    List<Timetable> findByTeacherTeacherId(Long teacherId);
    
    List<Timetable> findByRoomRoomId(Long roomId);
    
    @Query("SELECT t FROM Timetable t WHERE t.teacher.teacherId = :teacherId " +
           "AND t.day = :day AND t.startTime = :startTime")
    List<Timetable> findConflictingTeacherSlots(
        @Param("teacherId") Long teacherId,
        @Param("day") String day,
        @Param("startTime") LocalTime startTime
    );
    
    @Query("SELECT t FROM Timetable t WHERE t.room.roomId = :roomId " +
           "AND t.day = :day AND t.startTime = :startTime")
    List<Timetable> findConflictingRoomSlots(
        @Param("roomId") Long roomId,
        @Param("day") String day,
        @Param("startTime") LocalTime startTime
    );
    
    @Query("SELECT t FROM Timetable t WHERE t.schoolClass.classId = :classId " +
           "AND t.day = :day AND t.startTime = :startTime")
    List<Timetable> findConflictingClassSlots(
        @Param("classId") Long classId,
        @Param("day") String day,
        @Param("startTime") LocalTime startTime
    );
    
    void deleteBySchoolClassClassId(Long classId);
}
