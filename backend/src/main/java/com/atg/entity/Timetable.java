package com.atg.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "timetable", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"class_id", "day", "start_time"}),
    @UniqueConstraint(columnNames = {"teacher_id", "day", "start_time"}),
    @UniqueConstraint(columnNames = {"room_id", "day", "start_time"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Timetable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long timetableId;

    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private SchoolClass schoolClass;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Column(nullable = false)
    private String day; // Monday, Tuesday, etc.

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    @Column
    private String semester; // Optional: Spring, Fall

    @Column
    private Integer year; // Optional: 2025
}
