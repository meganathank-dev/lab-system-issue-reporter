package com.labcare.model;

import jakarta.persistence.*;

@Entity
public class Lab {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=60) private String name;
    @Column(nullable=false, length=100) private String location;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="assistant_id") private User assistant;
    @Column(nullable=false) private boolean active=true;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getLocation(){return location;} public void setLocation(String v){location=v;}
    public User getAssistant(){return assistant;} public void setAssistant(User v){assistant=v;}
    public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
