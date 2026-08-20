package com.labcare.dto;
import com.labcare.model.Priority; import jakarta.validation.constraints.*;
public class IssueForm {
 @NotBlank @Size(min=5,max=100) private String title;
 @NotBlank @Size(min=15,max=1000) private String description;
 @NotNull private Priority priority;
 @NotNull private Long labId; @NotNull private Long systemId; @NotNull private Long categoryId;
 public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public Priority getPriority(){return priority;} public void setPriority(Priority v){priority=v;} public Long getLabId(){return labId;} public void setLabId(Long v){labId=v;}
 public Long getSystemId(){return systemId;} public void setSystemId(Long v){systemId=v;} public Long getCategoryId(){return categoryId;} public void setCategoryId(Long v){categoryId=v;}
}
