package com.petsalud.backendpetsalud.controller;

import java.util.Map;

import org.springframework.hateoas.MediaTypes;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petsalud.backendpetsalud.security.JwtService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping(value = "/api/auth", produces = MediaTypes.HAL_JSON_VALUE)
@Tag(name = "Auth", description = "Permite iniciar sesión.")
public class AuthController {
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authManager, JwtService jwtService){
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    @Operation(summary="Inicia sesión como usuario.", description="Se requiere nombre de usuario, que es el correo, y la contraseña.")
    public ResponseEntity<Map<String, String>> login(@Valid @RequestBody LoginRequest request) {
        try {
            var auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));
            UserDetails user = (UserDetails) auth.getPrincipal();
            return ResponseEntity.ok(Map.of("token", jwtService.generateToken(user), "type", "Bearer"));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body(Map.of("error", "Credenciales incorrectas"));
        } 
    }

    public record LoginRequest(@NotBlank String username, @NotBlank String password) {}
}
