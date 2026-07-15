package com.examly.springapp.repository;

import com.examly.springapp.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TemplateRepository extends JpaRepository<Template, Long> {
    List<Template> findByIsPublicTrue();
    List<Template> findByIsPublicTrueOrCreatorId(Long creatorId);
}
