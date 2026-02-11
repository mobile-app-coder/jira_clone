package com.coder.jira_clone.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity(name = "jira_user")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class User extends BaseEntity {
    private String userName;
    private String email;
    private String password;
    private String profilePicture;

    @Enumerated(EnumType.STRING)
    private JiraRole role;
}
