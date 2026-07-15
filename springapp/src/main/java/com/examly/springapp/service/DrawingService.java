package com.examly.springapp.service;

import com.examly.springapp.dto.DrawingDTO;
import com.examly.springapp.model.DrawingElement;
import com.examly.springapp.model.Whiteboard;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.DrawingElementRepository;
import com.examly.springapp.repository.WhiteboardRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DrawingService {

    private final DrawingElementRepository drawingElementRepository;
    private final WhiteboardRepository whiteboardRepository;
    private final UserRepository userRepository;

    public DrawingService(DrawingElementRepository drawingElementRepository,
                          WhiteboardRepository whiteboardRepository,
                          UserRepository userRepository) {
        this.drawingElementRepository = drawingElementRepository;
        this.whiteboardRepository = whiteboardRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public DrawingDTO addDrawingElement(DrawingDTO dto) {
        Whiteboard whiteboard = whiteboardRepository.findById(dto.getWhiteboardId())
                .orElseThrow(() -> new RuntimeException("Whiteboard not found with id: " + dto.getWhiteboardId()));
        User creator = userRepository.findById(dto.getCreatedById())
                .orElseThrow(() -> new UserNotFoundException("Creator user not found with id: " + dto.getCreatedById()));

        DrawingElement element = new DrawingElement();
        element.setWhiteboard(whiteboard);
        element.setElementType(dto.getElementType());
        element.setElementData(dto.getElementData());
        element.setPosition(dto.getPosition());
        element.setProperties(dto.getProperties());
        element.setCreatedBy(creator);

        DrawingElement saved = drawingElementRepository.save(element);
        return convertToDTO(saved);
    }

    public List<DrawingDTO> getDrawingElements(Long whiteboardId) {
        return drawingElementRepository.findByWhiteboardId(whiteboardId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public DrawingDTO getDrawingElementById(Long id) {
        DrawingElement element = drawingElementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drawing element not found with id: " + id));
        return convertToDTO(element);
    }

    @Transactional
    public DrawingDTO updateDrawingElement(Long id, DrawingDTO dto) {
        DrawingElement element = drawingElementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drawing element not found with id: " + id));
        element.setElementData(dto.getElementData());
        element.setPosition(dto.getPosition());
        element.setProperties(dto.getProperties());
        if (dto.getElementType() != null) {
            element.setElementType(dto.getElementType());
        }
        DrawingElement saved = drawingElementRepository.save(element);
        return convertToDTO(saved);
    }

    @Transactional
    public void deleteDrawingElement(Long id) {
        DrawingElement element = drawingElementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drawing element not found with id: " + id));
        drawingElementRepository.delete(element);
    }

    public DrawingDTO convertToDTO(DrawingElement element) {
        return new DrawingDTO(
                element.getId(),
                element.getWhiteboard().getId(),
                element.getElementType(),
                element.getElementData(),
                element.getPosition(),
                element.getProperties(),
                element.getCreatedBy().getId(),
                element.getCreatedDate(),
                element.getLastModified()
        );
    }
}
