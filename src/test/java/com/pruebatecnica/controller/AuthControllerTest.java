package com.pruebatecnica.controller;

import com.pruebatecnica.util.JwtUtilService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private UserDetailsService userDetailsService;

    @Mock
    private JwtUtilService jwtUtilService;

    @InjectMocks
    private AuthController controller;

    private MockMvc mvc;

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void login_ok_devuelveJwt() throws Exception {
        when(authenticationManager.authenticate(any())).thenReturn(mock(Authentication.class));

        UserDetails ud = User.withUsername("admin").password("x").authorities("ADMIN").build();
        when(userDetailsService.loadUserByUsername("admin")).thenReturn(ud);
        when(jwtUtilService.generateToken(ud)).thenReturn("token");

        mvc.perform(post("/auth/login").contentType(MediaType.APPLICATION_JSON).content("{\"user\":\"admin\",\"password\":\"pass\"}")).andExpect(status().isOk()).andExpect(content().string("token"));

        verify(authenticationManager).authenticate(any());
        verify(userDetailsService).loadUserByUsername("admin");
        verify(jwtUtilService).generateToken(ud);
    }

    @Test
    void login_credencialesInvalidas_devuelve401() throws Exception {
        when(authenticationManager.authenticate(any())).thenThrow(new RuntimeException("bad"));

        mvc.perform(post("/auth/login").contentType(MediaType.APPLICATION_JSON).content("{\"user\":\"admin\",\"password\":\"pass\"}")).andExpect(status().isUnauthorized()).andExpect(content().string("Invalid credentials"));

        verify(authenticationManager).authenticate(any());
        verifyNoInteractions(userDetailsService, jwtUtilService);
    }

    @Test
    void role_ok_devuelveAuthorities() throws Exception {
        when(authenticationManager.authenticate(any())).thenReturn(mock(Authentication.class));

        UserDetails ud = User.withUsername("admin").password("x").authorities(new SimpleGrantedAuthority("ADMIN")).build();
        when(userDetailsService.loadUserByUsername("admin")).thenReturn(ud);

        mvc.perform(post("/auth/role").contentType(MediaType.APPLICATION_JSON).content("{\"user\":\"admin\",\"password\":\"pass\"}")).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("ADMIN")));

        verify(authenticationManager).authenticate(any());
        verify(userDetailsService).loadUserByUsername("admin");
        verifyNoInteractions(jwtUtilService);
    }
}