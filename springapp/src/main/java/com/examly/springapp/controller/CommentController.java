package com.examly.springapp.controller;

import com.examly.springapp.dto.CommentDTO;
import com.examly.springapp.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/api/whiteboards/{id}/comments")
    public ResponseEntity<CommentDTO> addComment(@PathVariable("id") Long whiteboardId, @RequestBody CommentDTO dto) {
        dto.setWhiteboardId(whiteboardId);
        CommentDTO created = commentService.addComment(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/api/whiteboards/{id}/comments")
    public ResponseEntity<List<CommentDTO>> getComments(@PathVariable("id") Long whiteboardId) {
        List<CommentDTO> comments = commentService.getCommentsByWhiteboard(whiteboardId);
        return ResponseEntity.ok(comments);
    }

    @PutMapping("/api/comments/{id}/resolve")
    public ResponseEntity<CommentDTO> resolveComment(@PathVariable("id") Long id) {
        CommentDTO resolved = commentService.resolveComment(id);
        return ResponseEntity.ok(resolved);
    }

    @DeleteMapping("/api/comments/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable("id") Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.ok().build();
    }
}
