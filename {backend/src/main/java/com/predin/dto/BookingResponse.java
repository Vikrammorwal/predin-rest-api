package com.predin.dto;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class BookingResponse {
    public Long bookingId;
    public String confirmationCode, status, bookingTime, specialRequests;
    public LocalDate bookingDate;
    public Integer guests;
    public LocalDateTime createdAt, updatedAt;
    public Long customerId; public String customerName, customerPhone;
    public Long restaurantId; public String restaurantName, restaurantAddress, restaurantCity;
    public Long tableId; public String tableNumber; public Integer tableCapacity;
    public Long menuItemId; public String menuItemName; public BigDecimal menuItemPrice;
}
