package com.atg.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;

    @Column(nullable = false, unique = true)
    private String name;

    @Column
    private Integer capacity;

    @Column
    private String type; // e.g., Lab, Classroom, Lecture Hall

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private List<Timetable> timetables = new ArrayList<>();
}
