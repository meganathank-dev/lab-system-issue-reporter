package com.labcare.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Issue {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=100) private String title;
    @Column(nullable=false, length=1000) private String description;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private Priority priority;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private IssueStatus status=IssueStatus.OPEN;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) private User student;
    @ManyToOne(fetch=FetchType.LAZY) private User assistant;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) private Lab lab;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) private SystemAsset system;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) private Category category;
    @Column(length=500) private String resolutionNote;
    @Column(nullable=false, updatable=false) private LocalDateTime createdAt;
    @Column(nullable=false) private LocalDateTime updatedAt;
    @PrePersist void create(){createdAt=updatedAt=LocalDateTime.now();}
    @PreUpdate void update(){updatedAt=LocalDateTime.now();}
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public Priority getPriority(){return priority;} public void setPriority(Priority v){priority=v;}
    public IssueStatus getStatus(){return status;} public void setStatus(IssueStatus v){status=v;}
    public User getStudent(){return student;} public void setStudent(User v){student=v;}
    public User getAssistant(){return assistant;} public void setAssistant(User v){assistant=v;}
    public Lab getLab(){return lab;} public void setLab(Lab v){lab=v;}
    public SystemAsset getSystem(){return system;} public void setSystem(SystemAsset v){system=v;}
    public Category getCategory(){return category;} public void setCategory(Category v){category=v;}
    public String getResolutionNote(){return resolutionNote;} public void setResolutionNote(String v){resolutionNote=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
