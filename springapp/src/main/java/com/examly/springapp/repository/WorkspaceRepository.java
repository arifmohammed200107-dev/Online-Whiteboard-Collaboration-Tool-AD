package com.examly.springapp.repository;

import com.examly.springapp.model.Workspace;
import com.examly.springapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkspaceRepository extends JpaRepository<Workspace, Long> {
    List<Workspace> findByOwner(User owner);
    List<Workspace> findByOwnerIdAndIsActiveTrue(Long ownerId);
}
