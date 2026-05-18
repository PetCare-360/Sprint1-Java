package br.com.fiap.petcare360_java.dto;

public record AuthResponse(String token, String type, UserResponse user) {
}
