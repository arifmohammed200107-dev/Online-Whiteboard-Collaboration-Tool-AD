package com.examly.springapp.service;

import com.examly.springapp.dto.CommentDTO;
import com.examly.springapp.model.Comment;
import com.examly.springapp.model.Whiteboard;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.CommentRepository;
import com.examly.springapp.repository.WhiteboardRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final WhiteboardRepository whiteboardRepository;
    private final UserRepository userRepository;

    public CommentService(CommentRepository commentRepository,
                          WhiteboardRepository whiteboardRepository,
                          UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.whiteboardRepository = whiteboardRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CommentDTO addComment(CommentDTO dto) {
        Whiteboard whiteboard = whiteboardRepository.findById(dto.getWhiteboardId())
                .orElseThrow(() -> new RuntimeException("Whiteboard not found with id: " + dto.getWhiteboardId()));
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + dto.getUserId()));

        Comment comment = new Comment();
        comment.setWhiteboard(whiteboard);
        comment.setUser(user);
        comment.setContent(dto.getContent());
        comment.setPosition(dto.getPosition());
        comment.setElementId(dto.getElementId());
        comment.setIsResolved(dto.getIsResolved() != null ? dto.getIsResolved() : false);

        Comment saved = commentRepository.save(comment);
        return convertToDTO(saved);
    }

    public List<CommentDTO> getCommentsByWhiteboard(Long whiteboardId) {
        return commentRepository.findByWhiteboardId(whiteboardId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CommentDTO resolveComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found with id: " + id));
        comment.setIsResolved(true);
        Comment saved = commentRepository.save(comment);
        return convertToDTO(saved);
    }

    @Transactional
    public void deleteComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found with id: " + id));
        commentRepository.delete(comment);
    }

    public CommentDTO convertToDTO(Comment comment) {
        return new CommentDTO(
                comment.getId(),
                comment.getWhiteboard().getId(),
                comment.getUser().getId(),
                comment.getContent(),
                comment.getPosition(),
                comment.getElementId(),
                comment.getCreatedDate(),
                comment.getIsResolved()
        );
    }
}
