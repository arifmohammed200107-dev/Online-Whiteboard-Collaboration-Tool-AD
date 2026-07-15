package com.examly.springapp.model;

import javax.persistence.*;
import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "workspace_members")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkspaceMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "workspace_id", nullable = false)
    private Workspace workspace;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(length = 50)
    private String role; // VIEWER, COLLABORATOR, TEAM_LEAD, WORKSPACE_OWNER, ADMIN

    @Column(columnDefinition = "TEXT")
    private String permissions;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "invited_date")
    private Date invitedDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "joined_date")
    private Date joinedDate;

    @Column(length = 50)
    private String status; // PENDING, ACCEPTED, DECLINED
}
