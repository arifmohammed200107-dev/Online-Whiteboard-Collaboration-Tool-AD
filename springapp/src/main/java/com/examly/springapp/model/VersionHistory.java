package com.examly.springapp.model;

import javax.persistence.*;
import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "version_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VersionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "whiteboard_id", nullable = false)
    private Whiteboard whiteboard;

    @Column(name = "version_number", nullable = false)
    private Integer versionNumber;

    @Lob
    @Column(name = "change_data", columnDefinition = "LONGTEXT")
    private String changeData; // Store JSON as string

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "change_by", nullable = false)
    private User changeBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "change_date", updatable = false)
    private Date changeDate;

    @Column(name = "change_description")
    private String changeDescription;

    @PrePersist
    protected void onCreate() {
        changeDate = new Date();
    }
}
