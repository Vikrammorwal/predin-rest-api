package com.predin.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
@Data @NoArgsConstructor @AllArgsConstructor
public class BookingRequest {
    @NotNull public Long restaurantId;
    @NotNull public Long tableId;
    public Long menuItemId;
    @NotNull public LocalDate bookingDate;
    @NotBlank public String bookingTime;
    @NotNull @Min(1) public Integer guests;
    public String specialRequests;
}
