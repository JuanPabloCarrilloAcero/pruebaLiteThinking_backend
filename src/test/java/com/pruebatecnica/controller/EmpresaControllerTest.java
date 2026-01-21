package com.pruebatecnica.controller;

import com.pruebatecnica.service.EmpresaService;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EmpresaControllerTest {

    @Mock
    private EmpresaService empresaService;

    @InjectMocks
    private EmpresaController controller;

    private MockMvc mvc;

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void deleteEmpresaById_delegaEnService() throws Exception {
        doReturn(ResponseEntity.ok("ok"))
                .when(empresaService).deleteEmpresaByIdService("900123");

        mvc.perform(delete("/secure/empresas/delete/900123"))
                .andExpect(status().isOk())
                .andExpect(content().string("ok"));

        verify(empresaService).deleteEmpresaByIdService("900123");
    }

    @Test
    void saveEmpresa_delegaEnService() throws Exception {
        doReturn(ResponseEntity.ok("ok"))
                .when(empresaService).saveEmpresaService(any());

        mvc.perform(post("/secure/empresas/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nit\":\"900123\",\"nombre\":\"ACME\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("ok"));

        verify(empresaService).saveEmpresaService(any());
    }
}