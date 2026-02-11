package com.coder.jira_clone.repository;

import com.coder.jira_clone.entity.TaskFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FileRepository extends JpaRepository<TaskFile, Long> {
    Optional<TaskFile> findByUuid(UUID uuid);
}
