package com.examly.springapp.controller;

import com.examly.springapp.dto.WhiteboardDTO;
import com.examly.springapp.service.WhiteboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
public class WhiteboardController {

    private final WhiteboardService whiteboardService;

    public WhiteboardController(WhiteboardService whiteboardService) {
        this.whiteboardService = whiteboardService;
    }

    @PostMapping("/api/workspaces/{workspaceId}/whiteboards")
    public ResponseEntity<WhiteboardDTO> createWhiteboard(@PathVariable("workspaceId") Long workspaceId,
                                                           @RequestBody WhiteboardDTO dto) {
        WhiteboardDTO created = whiteboardService.createWhiteboard(workspaceId, dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/api/workspaces/{workspaceId}/whiteboards")
    public ResponseEntity<List<WhiteboardDTO>> getWorkspaceWhiteboards(@PathVariable("workspaceId") Long workspaceId) {
        List<WhiteboardDTO> whiteboards = whiteboardService.getWhiteboardsByWorkspace(workspaceId);
        return ResponseEntity.ok(whiteboards);
    }

    @GetMapping("/api/whiteboards/{id}")
    public ResponseEntity<WhiteboardDTO> getWhiteboardDetails(@PathVariable("id") Long id) {
        WhiteboardDTO whiteboard = whiteboardService.getWhiteboardById(id);
        return ResponseEntity.ok(whiteboard);
    }

    @PutMapping("/api/whiteboards/{id}")
    public ResponseEntity<WhiteboardDTO> updateWhiteboard(@PathVariable("id") Long id,
                                                           @RequestBody WhiteboardDTO dto) {
        WhiteboardDTO updated = whiteboardService.updateWhiteboard(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/api/whiteboards/{id}")
    public ResponseEntity<Void> deleteWhiteboard(@PathVariable("id") Long id) {
        whiteboardService.deleteWhiteboard(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/api/whiteboards/{id}/export")
    public ResponseEntity<String> exportWhiteboard(@PathVariable("id") Long id) {
        WhiteboardDTO whiteboard = whiteboardService.getWhiteboardById(id);
        return ResponseEntity.ok(whiteboard.getCanvasData());
    }

    @PostMapping("/api/whiteboards/{id}/share")
    public ResponseEntity<String> shareWhiteboard(@PathVariable("id") Long id) {
        return ResponseEntity.ok("http://localhost:8080/api/whiteboards/" + id);
    }
}
