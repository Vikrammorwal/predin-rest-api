package com.predin.dto;
import lombok.*;
import java.math.BigDecimal;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class MenuItemResponse {
    public Long menuId;
    public String itemName, description, category;
    public BigDecimal price;
    public Integer isVeg, isAvailable;
    public Long restaurantId;
    public String restaurantName;
}
