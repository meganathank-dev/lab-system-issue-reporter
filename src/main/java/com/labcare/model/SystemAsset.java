package com.labcare.model;

import jakarta.persistence.*;

@Entity @Table(name="lab_systems", uniqueConstraints=@UniqueConstraint(columnNames={"lab_id","asset_number"}))
public class SystemAsset {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="asset_number", nullable=false, length=30) private String number;
    @Column(nullable=false, length=80) private String name;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private AssetStatus status=AssetStatus.ACTIVE;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="lab_id") private Lab lab;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNumber(){return number;} public void setNumber(String v){number=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public AssetStatus getStatus(){return status;} public void setStatus(AssetStatus v){status=v;}
    public Lab getLab(){return lab;} public void setLab(Lab v){lab=v;}
}
