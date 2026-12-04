package com.example.demo.Config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;

class SecurityConfigTest {

    private final SecurityConfig securityConfig = new SecurityConfig();

    @Test
    void redirectsUserToUserDashboard() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        var authentication = UsernamePasswordAuthenticationToken.authenticated(
                "user@example.com", "password", AuthorityUtils.createAuthorityList("ROLE_USER"));

        securityConfig.roleBasedAuthenticationSuccessHandler()
                .onAuthenticationSuccess(request, response, authentication);

        assertEquals("/user/dashboard", response.getRedirectedUrl());
    }

    @Test
    void redirectsAdminToAdminDashboard() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        var authentication = UsernamePasswordAuthenticationToken.authenticated(
                "admin@example.com", "password", AuthorityUtils.createAuthorityList("ROLE_ADMIN"));

        securityConfig.roleBasedAuthenticationSuccessHandler()
                .onAuthenticationSuccess(request, response, authentication);

        assertEquals("/admin/dashboard", response.getRedirectedUrl());
    }
}
