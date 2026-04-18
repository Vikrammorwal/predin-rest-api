package com.predin.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
@Data @NoArgsConstructor @AllArgsConstructor
public class MenuItemRequest {
    @NotBlank public String itemName;
    public String description, category;
    @NotNull @DecimalMin("0.01") public BigDecimal price;
    public Integer isVeg = 1;
    public Integer isAvailable = 1;
}
