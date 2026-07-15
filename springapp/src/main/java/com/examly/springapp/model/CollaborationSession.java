package com.examly.springapp.model;

import javax.persistence.*;
import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "collaboration_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CollaborationSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "workspace_id", nullable = false)
    private Workspace workspace;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "session_start")
    private Date sessionStart;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "session_end")
    private Date sessionEnd;

    @Column(name = "action_count")
    private Integer actionCount = 0;

    @Column(name = "cursor_data", columnDefinition = "TEXT")
    private String cursorData; // Store JSON as string

    @PrePersist
    protected void onCreate() {
        sessionStart = new Date();
    }
}
