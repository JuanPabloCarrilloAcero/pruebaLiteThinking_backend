package com.pruebatecnica.controller;

import com.pruebatecnica.service.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EmailControllerTest {

    @Mock
    private EmailService emailService;

    @InjectMocks
    private EmailController controller;

    private MockMvc mvc;

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void sendEmail_delegaEnService() throws Exception {
        doReturn(ResponseEntity.ok("ok"))
                .when(emailService).sendEmail("a@b.com", "900123");

        mvc.perform(post("/secure/emails/send")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"to\":\"a@b.com\",\"emailBody\":\"900123\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("ok"));

        verify(emailService).sendEmail("a@b.com", "900123");
    }
}