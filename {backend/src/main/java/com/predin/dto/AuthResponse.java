package com.predin.dto;
import lombok.*;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class AuthResponse {
    private String token;
    private String tokenType;
    private String role;
    private Long userId;
    private String fullName;
    private String email;
    private String message;
}
