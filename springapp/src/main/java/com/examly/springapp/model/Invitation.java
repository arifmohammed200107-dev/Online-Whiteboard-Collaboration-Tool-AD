package com.examly.springapp.model;

import javax.persistence.*;
import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "invitations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Invitation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "workspace_id", nullable = false)
    private Workspace workspace;

    @Column(nullable = false, length = 100)
    private String email;

    @Column(length = 50)
    private String role; // VIEWER, COLLABORATOR, TEAM_LEAD, WORKSPACE_OWNER, ADMIN

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "invited_by", nullable = false)
    private User invitedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "invited_date", updatable = false)
    private Date invitedDate;

    @Column(length = 50)
    private String status; // PENDING, ACCEPTED, DECLINED, EXPIRED

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "expiry_date")
    private Date expiryDate;

    @Column(nullable = false, unique = true)
    private String token;

    @PrePersist
    protected void onCreate() {
        invitedDate = new Date();
    }
}
