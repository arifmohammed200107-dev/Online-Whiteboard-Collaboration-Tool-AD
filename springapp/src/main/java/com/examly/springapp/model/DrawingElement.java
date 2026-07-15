package com.examly.springapp.model;

import javax.persistence.*;
import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "drawing_elements")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DrawingElement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "whiteboard_id", nullable = false)
    private Whiteboard whiteboard;

    @Column(name = "element_type", length = 50)
    private String elementType; // ENUM: FREEHAND, SHAPE, TEXT, IMAGE, ANNOTATION

    @Lob
    @Column(name = "element_data", nullable = false, columnDefinition = "TEXT")
    private String elementData; // Store JSON as string

    @Column(columnDefinition = "TEXT")
    private String position; // Store JSON as string

    @Column(columnDefinition = "TEXT")
    private String properties; // Store JSON as string

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_date", updatable = false)
    private Date createdDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "last_modified")
    private Date lastModified;

    @PrePersist
    protected void onCreate() {
        createdDate = new Date();
        lastModified = new Date();
    }

    @PreUpdate
    protected void onUpdate() {
        lastModified = new Date();
    }
}
