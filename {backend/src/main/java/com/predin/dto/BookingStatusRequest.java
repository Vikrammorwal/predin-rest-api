package com.predin.dto;
import jakarta.validation.constraints.*;
import lombok.*;
@Data @NoArgsConstructor @AllArgsConstructor
public class BookingStatusRequest {
    @NotBlank @Pattern(regexp="CONFIRMED|REJECTED|COMPLETED|CANCELLED") public String status;
}
