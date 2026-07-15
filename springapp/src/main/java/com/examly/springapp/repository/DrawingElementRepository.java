package com.examly.springapp.repository;

import com.examly.springapp.model.DrawingElement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DrawingElementRepository extends JpaRepository<DrawingElement, Long> {
    List<DrawingElement> findByWhiteboardId(Long whiteboardId);
}
