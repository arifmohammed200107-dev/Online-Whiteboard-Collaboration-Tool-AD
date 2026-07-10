package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Session;

@Repository
public interface SessionRepository extends JpaRepository<Session, Integer> {

}
