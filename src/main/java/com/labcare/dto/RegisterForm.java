package com.labcare.dto;
import jakarta.validation.constraints.*;
public class RegisterForm {
 @NotBlank @Size(min=3,max=80) private String fullName;
 @NotBlank @Email private String email;
 @NotBlank @Size(min=8,max=72) private String password;
 @NotBlank private String confirmPassword;
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getConfirmPassword(){return confirmPassword;} public void setConfirmPassword(String v){confirmPassword=v;}
}
