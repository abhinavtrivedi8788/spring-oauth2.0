package com.spring.security.oauth2.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth/api")
public class AuthController {

    @GetMapping("/non-secure")
    public ResponseEntity<?> nonSecure() {
        return ResponseEntity.ok("Non secure Rest End point called");
    }

    @GetMapping("/secure")
    public ResponseEntity<?> secure() {
        OAuth2AuthenticationToken authentication = (OAuth2AuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok("Secure Rest End point called  after oauth 2.0 "
                + authentication.getPrincipal());
    }
}
