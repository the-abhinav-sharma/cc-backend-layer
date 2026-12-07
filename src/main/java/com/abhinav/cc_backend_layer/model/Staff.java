package com.abhinav.cc_backend_layer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "staff")
@Data
public class Staff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String role;
    @Column(name = "has_morning_shift", nullable = false)
    private boolean hasMorningShift;

    @Column(name = "has_evening_shift", nullable = false)
    private boolean hasEveningShift;
    private boolean active;
}

