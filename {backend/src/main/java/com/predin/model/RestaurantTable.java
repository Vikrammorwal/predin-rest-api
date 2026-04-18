package com.predin.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "TABLES")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantTable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "table_seq")
    @SequenceGenerator(name = "table_seq", sequenceName = "SEQ_TABLE_ID", allocationSize = 1)
    @Column(name = "TABLE_ID")
    private Long tableId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESTAURANT_ID", nullable = false)
    private Restaurant restaurant;

    @Column(name = "TABLE_NUMBER", nullable = false, length = 10)
    private String tableNumber;

    @Column(name = "CAPACITY", nullable = false)
    private Integer capacity;

    @Column(name = "STATUS", length = 20)
    private String status = "AVAILABLE"; // AVAILABLE, OCCUPIED, RESERVED, INACTIVE
}
