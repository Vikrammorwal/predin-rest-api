package com.predin.dto;
import jakarta.validation.constraints.*;
import lombok.*;
@Data @NoArgsConstructor @AllArgsConstructor
public class TableRequest {
    @NotBlank public String tableNumber;
    @NotNull @Min(1) public Integer capacity;
    public String status = "AVAILABLE";
}
