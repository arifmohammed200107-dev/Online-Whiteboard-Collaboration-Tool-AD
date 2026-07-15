package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import java.util.Collections;

@Service
public class WebSocketService {

    private final ConcurrentHashMap<Long, Set<String>> activeWorkspaceUsers = new ConcurrentHashMap<>();

    public void registerUserPresence(Long workspaceId, String username) {
        activeWorkspaceUsers.computeIfAbsent(workspaceId, k -> ConcurrentHashMap.newKeySet()).add(username);
    }

    public void removeUserPresence(Long workspaceId, String username) {
        Set<String> users = activeWorkspaceUsers.get(workspaceId);
        if (users != null) {
            users.remove(username);
            if (users.isEmpty()) {
                activeWorkspaceUsers.remove(workspaceId);
            }
        }
    }

    public Set<String> getActiveUsers(Long workspaceId) {
        return activeWorkspaceUsers.getOrDefault(workspaceId, Collections.emptySet());
    }

    public void handleDrawingSynchronization(Long whiteboardId, String drawingData) {
        // Can be extended for background processing or history logging
    }
}
