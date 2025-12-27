package com.atg.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "classes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SchoolClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long classId;

    @Column(nullable = false)
    private String name; // e.g., "10th Grade A"

    @Column
    private Integer studentCount;

    @Column
    private String section;

    @OneToMany(mappedBy = "schoolClass", cascade = CascadeType.ALL)
    private List<Timetable> timetables = new ArrayList<>();
}
