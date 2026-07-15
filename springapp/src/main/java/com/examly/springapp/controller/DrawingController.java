package com.examly.springapp.controller;

import com.examly.springapp.dto.DrawingDTO;
import com.examly.springapp.service.DrawingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/drawings")
@SecurityRequirement(name = "Bearer Authentication")
public class DrawingController {

    private final DrawingService drawingService;

    public DrawingController(DrawingService drawingService) {
        this.drawingService = drawingService;
    }

    @PostMapping
    public ResponseEntity<DrawingDTO> addDrawingElement(@RequestBody DrawingDTO dto) {
        DrawingDTO created = drawingService.addDrawingElement(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/whiteboard/{whiteboardId}")
    public ResponseEntity<List<DrawingDTO>> getDrawingElements(@PathVariable("whiteboardId") Long whiteboardId) {
        List<DrawingDTO> elements = drawingService.getDrawingElements(whiteboardId);
        return ResponseEntity.ok(elements);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DrawingDTO> getDrawingElementById(@PathVariable("id") Long id) {
        DrawingDTO element = drawingService.getDrawingElementById(id);
        return ResponseEntity.ok(element);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DrawingDTO> updateDrawingElement(@PathVariable("id") Long id, @RequestBody DrawingDTO dto) {
        DrawingDTO updated = drawingService.updateDrawingElement(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDrawingElement(@PathVariable("id") Long id) {
        drawingService.deleteDrawingElement(id);
        return ResponseEntity.ok().build();
    }
}
