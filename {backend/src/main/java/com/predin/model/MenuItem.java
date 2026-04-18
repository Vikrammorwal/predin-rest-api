package com.predin.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "MENU_ITEMS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "menu_seq")
    @SequenceGenerator(name = "menu_seq", sequenceName = "SEQ_MENU_ID", allocationSize = 1)
    @Column(name = "MENU_ID")
    private Long menuId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESTAURANT_ID", nullable = false)
    private Restaurant restaurant;

    @Column(name = "ITEM_NAME", nullable = false, length = 150)
    private String itemName;

    @Column(name = "DESCRIPTION", length = 300)
    private String description;

    @Column(name = "PRICE", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "CATEGORY", length = 50)
    private String category;

    @Column(name = "IS_VEG")
    private Integer isVeg = 1;

    @Column(name = "IS_AVAILABLE")
    private Integer isAvailable = 1;
}
