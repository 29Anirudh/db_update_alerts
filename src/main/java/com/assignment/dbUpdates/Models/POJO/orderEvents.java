package com.assignment.dbUpdates.Models.POJO;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data

@Entity
public class orderEvents {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int eventid;
    private int order_id;
    @Column(length = 100)
    private String event;
    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;
    private boolean isProcessed;
}
