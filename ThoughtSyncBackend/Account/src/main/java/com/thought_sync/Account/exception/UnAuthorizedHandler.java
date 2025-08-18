package com.thought_sync.Account.exception;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;
import java.time.Instant;

public class UnAuthorizedHandler implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {

        String failMsg = (authException != null && authException.getMessage() != null)? authException.getMessage() : "Authentication Failed!";
        String urlPath =request.getMethod() + " " + request.getRequestURI();
        Instant now = Instant.now();
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setHeader("X-Error-Reason", HttpStatus.UNAUTHORIZED.value() + " " + "Authentication Failed!");
        response.setContentType(MediaType.APPLICATION_JSON.toString());
        String errBody = String.format("{\"timestamp\": \"%s\", \"status\": %d, \"error\": \"%s\", \"message\": \"%s\", \"path\": \"%s\"}",
                now, HttpStatus.UNAUTHORIZED.value(), HttpStatus.UNAUTHORIZED.getReasonPhrase(),
                failMsg, urlPath);
    }
}
