package com.thought_sync.Account.exception;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import java.io.IOException;
import java.time.Instant;

public class ForbiddenHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException e) throws IOException, ServletException {

        String failMsg = (e != null && e.getMessage() != null)? e.getMessage() : "Access Denied!";
        String urlPath =request.getMethod() + " " + request.getRequestURI();
        Instant now = Instant.now();
        response.setStatus(HttpStatus.FORBIDDEN.value());
        response.setHeader("X-Error-Reason", HttpStatus.FORBIDDEN.value() + " " + "Access Denied!");
        response.setContentType(MediaType.APPLICATION_JSON.toString());
        String errBody = String.format("{\"timestamp\": \"%s\", \"status\": %d, \"error\": \"%s\", \"message\": \"%s\", \"path\": \"%s\"}",
                now, HttpStatus.FORBIDDEN.value(), HttpStatus.FORBIDDEN.getReasonPhrase(),
                failMsg, urlPath);

    }

}
