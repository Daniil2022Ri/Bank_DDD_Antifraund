package com.bank.authorization.controllers;

import com.bank.authorization.dtos.auth.LoginRequest;
import com.bank.authorization.entities.Role;
import com.bank.authorization.handlers.GlobalExceptionHandler;
import com.bank.authorization.services.CustomUserDetailsService;
import com.bank.authorization.utils.JwtTokenUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Collections;

import static com.bank.authorization.utils.TestConstant.ENDPOINT_AUTH;
import static com.bank.authorization.utils.TestConstant.ERROR_BAD_CREDENTIALS;
import static com.bank.authorization.utils.TestConstant.HEADER_VALID_TOKEN;
import static com.bank.authorization.utils.TestConstant.LOGIN_PASSWORD;
import static com.bank.authorization.utils.TestConstant.LOGIN_USERNAME;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private CustomUserDetailsService userDetailsService;
    @Mock
    private AuthenticationManager authenticationManager;
    @Mock
    private JwtTokenUtils jwtTokenUtils;
    @InjectMocks
    private AuthController authController;

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(authController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void getToken_validCredentials() throws Exception {
        LoginRequest loginRequest = new LoginRequest(
                LOGIN_USERNAME, LOGIN_PASSWORD
        );
        String loginJson = objectMapper.writeValueAsString(loginRequest);
        UserDetails userDetails = new User(loginRequest.getUsername(), loginRequest.getPassword(),
                Collections.singleton(new SimpleGrantedAuthority(Role.ROLE_ADMIN.name())));
        UsernamePasswordAuthenticationToken validAuthToken =
                new UsernamePasswordAuthenticationToken(userDetails, null,
                        userDetails.getAuthorities());
        String token = HEADER_VALID_TOKEN;

        doReturn(validAuthToken).when(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        doReturn(userDetails).when(userDetailsService).loadUserByUsername(anyString());
        doReturn(token).when(jwtTokenUtils).generateToken(any(UserDetails.class));


        mockMvc.perform(post(ENDPOINT_AUTH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value(token));

        verify(userDetailsService).loadUserByUsername(loginRequest.getUsername());
        verify(jwtTokenUtils).generateToken(userDetails);
    }

    @Test
    void getToken_badCredentials() throws Exception {
        LoginRequest loginRequest = new LoginRequest(
                LOGIN_USERNAME, LOGIN_PASSWORD
        );
        String loginJson = objectMapper.writeValueAsString(loginRequest);

        doThrow(BadCredentialsException.class)
                .when(authenticationManager)
                .authenticate(any(UsernamePasswordAuthenticationToken.class));

        mockMvc.perform(post(ENDPOINT_AUTH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value(ERROR_BAD_CREDENTIALS));
    }
}