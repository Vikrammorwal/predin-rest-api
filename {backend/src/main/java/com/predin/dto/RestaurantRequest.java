package com.predin.dto;
import jakarta.validation.constraints.*;
import lombok.*;
@Data @NoArgsConstructor @AllArgsConstructor
public class RestaurantRequest {
    @NotBlank(message="Name required") public String name;
    public String cuisineType, address, city, phone, email, description, openingTime, closingTime;
}
