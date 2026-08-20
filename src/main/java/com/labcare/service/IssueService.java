package com.labcare.service;
import com.labcare.dto.IssueForm; import com.labcare.model.*; import com.labcare.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class IssueService { private final IssueRepository issues; private final UserRepository users; private final LabRepository labs; private final SystemAssetRepository systems; private final CategoryRepository categories;
 public IssueService(IssueRepository i,UserRepository u,LabRepository l,SystemAssetRepository s,CategoryRepository c){issues=i;users=u;labs=l;systems=s;categories=c;}
 @Transactional public Issue create(IssueForm f,String email){User student=users.findByEmailIgnoreCase(email).orElseThrow();Lab lab=labs.findById(f.getLabId()).orElseThrow();SystemAsset system=systems.findById(f.getSystemId()).orElseThrow();
  if(!system.getLab().getId().equals(lab.getId()))throw new IllegalArgumentException("Selected system does not belong to the lab");
  Issue i=new Issue();i.setTitle(f.getTitle().trim());i.setDescription(f.getDescription().trim());i.setPriority(f.getPriority());i.setLab(lab);i.setSystem(system);i.setCategory(categories.findById(f.getCategoryId()).orElseThrow());i.setStudent(student);i.setAssistant(lab.getAssistant());return issues.save(i);}
}
