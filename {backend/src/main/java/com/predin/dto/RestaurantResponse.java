package com.predin.dto;
import lombok.*;
import java.time.LocalDateTime;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class RestaurantResponse {
    public Long restaurantId;
    public String name, cuisineType, address, city, phone, email, description, openingTime, closingTime;
    public Integer isActive;
    public LocalDateTime createdAt;
    public Long ownerId;
    public String ownerName, ownerEmail;
}
