package com.labcare.controller;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc; import org.springframework.boot.test.context.SpringBootTest; import org.springframework.security.test.context.support.WithMockUser; import org.springframework.test.web.servlet.MockMvc; import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get; import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc class SecurityAccessTest { @Autowired MockMvc mvc;
 @Test void anonymousIsRedirectedFromAdmin()throws Exception{mvc.perform(get("/admin/dashboard")).andExpect(status().is3xxRedirection());}
 @Test @WithMockUser(roles="STUDENT") void studentCannotOpenAdmin()throws Exception{mvc.perform(get("/admin/dashboard")).andExpect(status().isForbidden());}
 @Test @WithMockUser(username="student@labcare.edu",roles="STUDENT") void studentDashboardOpens()throws Exception{mvc.perform(get("/student/dashboard")).andExpect(status().isOk());}
}
