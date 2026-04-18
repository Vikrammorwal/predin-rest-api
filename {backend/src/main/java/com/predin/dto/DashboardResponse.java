package com.predin.dto;
import lombok.*;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class DashboardResponse {
    public String restaurantName, restaurantCity;
    public long totalBookings, pendingBookings, confirmedBookings, completedBookings;
    public long cancelledBookings, rejectedBookings;
    public long totalTables, availableTables, occupiedTables, totalMenuItems;
}
