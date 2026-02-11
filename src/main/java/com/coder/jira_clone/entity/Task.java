package com.coder.jira_clone.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Task extends BaseEntity {

    private String title;
    private String description;
    private String status;
    private String priority;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigneeId", referencedColumnName = "id")
    private User assigneeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reporterId", referencedColumnName = "id")
    private User reporterId;

    @OneToMany(mappedBy = "taskId", fetch = FetchType.LAZY)
    private List<TaskFile> files = new ArrayList<>();
}
