package com.examly.springapp.model;

import javax.persistence.*;
import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "templates")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Template {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "creator_id", nullable = false)
    private User creator;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Lob
    @Column(name = "template_data", columnDefinition = "LONGTEXT")
    private String templateData; // Store JSON as string

    @Column(length = 50)
    private String category;

    @Column(name = "is_public")
    private Boolean isPublic = true;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_date", updatable = false)
    private Date createdDate;

    @Column(name = "usage_count")
    private Integer usageCount = 0;

    @PrePersist
    protected void onCreate() {
        createdDate = new Date();
    }
}
