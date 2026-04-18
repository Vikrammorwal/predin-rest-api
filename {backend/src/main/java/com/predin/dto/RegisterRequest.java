package com.predin.dto;
import jakarta.validation.constraints.*;
import lombok.*;
@Data @NoArgsConstructor @AllArgsConstructor
public class RegisterRequest {
    @NotBlank(message="Full name required") public String fullName;
    @NotBlank @Email(message="Valid email required") public String email;
    @NotBlank @Size(min=6,message="Min 6 chars") public String password;
    public String phone;
    @NotBlank @Pattern(regexp="CUSTOMER|OWNER",message="Role must be CUSTOMER or OWNER") public String role;
}
