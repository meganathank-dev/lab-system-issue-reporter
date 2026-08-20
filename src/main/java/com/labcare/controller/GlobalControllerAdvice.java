package com.labcare.controller;
import org.springframework.web.bind.annotation.ControllerAdvice; import org.springframework.web.bind.annotation.ModelAttribute; import java.time.Year;
@ControllerAdvice public class GlobalControllerAdvice { @ModelAttribute("currentYear") public int year(){return Year.now().getValue();} }
