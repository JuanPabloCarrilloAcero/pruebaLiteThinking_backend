package com.pruebatecnica.controller;

import com.pruebatecnica.service.ProductoService;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProductoControllerTest {

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private ProductoController controller;

    private MockMvc mvc;

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void saveProducto_delegaEnService() throws Exception {
        doReturn(ResponseEntity.ok("ok"))
                .when(productoService).saveProductoService("{}");

        mvc.perform(post("/secure/productos/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(content().string("ok"));

        verify(productoService).saveProductoService("{}");
    }

    @Test
    void getProductoById_delegaEnService() throws Exception {
        doReturn(ResponseEntity.ok("resp"))
                .when(productoService).getProductoByIdService("P1");

        mvc.perform(get("/secure/productos/id/P1"))
                .andExpect(status().isOk())
                .andExpect(content().string("resp"));

        verify(productoService).getProductoByIdService("P1");
    }
}