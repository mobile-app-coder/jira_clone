package com.coder.jira_clone.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class TaskFile {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();
    private String fileName;
    private String fileType;
    private String fileUrl;
    private Long size;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "taskId", referencedColumnName = "id")
    private Task taskId;


    @OneToOne
    @JoinColumn(name = "owner")
    private User owner;

    @Column(nullable = false)
    private String storagePath;  //

    private Instant createdAt = Instant.now();
}
