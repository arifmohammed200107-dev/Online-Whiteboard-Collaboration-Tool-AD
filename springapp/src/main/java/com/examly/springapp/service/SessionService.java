package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Session;
import com.examly.springapp.repository.SessionRepository;

@Service
public class SessionService {

    @Autowired
    private SessionRepository sessionRepository;

    public Session createSession(Session session) {
        return sessionRepository.save(session);
        }

        public List<Session> getAllSessions() {
            return sessionRepository.findAll();
            }

            public Optional<Session> getSessionById(Integer id) {
                return sessionRepository.findById(id);
                }
            }
            