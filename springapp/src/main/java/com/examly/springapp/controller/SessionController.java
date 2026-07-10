package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Session;
import com.examly.springapp.service.SessionService;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    @Autowired
    private SessionService sessionService;

    @PostMapping
    public ResponseEntity<Session> createSession(@RequestBody Session session) {

        Session savedSession = sessionService.createSession(session);

        return ResponseEntity.ok(savedSession);
        }

        @GetMapping
        public ResponseEntity<List<Session>> getAllSessions() {

            return ResponseEntity.ok(sessionService.getAllSessions());

        }

        @GetMapping("/{id}")
        public ResponseEntity<Session> getSessionById(@PathVariable Integer id) {

            Optional<Session> session = sessionService.getSessionById(id);

            if(session.isPresent()){
                return ResponseEntity.ok(session.get());
                }

                return ResponseEntity.notFound().build();

            }

        }
        