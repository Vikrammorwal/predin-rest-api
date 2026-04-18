package com.predin.dto;
import lombok.*;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class TableResponse {
    public Long tableId;
    public String tableNumber;
    public Integer capacity;
    public String status;
    public Long restaurantId;
    public String restaurantName;
}
