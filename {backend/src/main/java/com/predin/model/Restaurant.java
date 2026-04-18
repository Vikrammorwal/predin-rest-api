package com.predin.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "RESTAURANTS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rest_seq")
    @SequenceGenerator(name = "rest_seq", sequenceName = "SEQ_RESTAURANT_ID", allocationSize = 1)
    @Column(name = "RESTAURANT_ID")
    private Long restaurantId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OWNER_ID", nullable = false)
    private User owner;

    @NotBlank(message = "Restaurant name is required")
    @Column(name = "NAME", nullable = false, length = 150)
    private String name;

    @Column(name = "CUISINE_TYPE", length = 100)
    private String cuisineType;

    @Column(name = "ADDRESS", length = 300)
    private String address;

    @Column(name = "CITY", length = 100)
    private String city;

    @Column(name = "PHONE", length = 15)
    private String phone;

    @Column(name = "EMAIL", length = 150)
    private String email;

    @Column(name = "DESCRIPTION", length = 500)
    private String description;

    @Column(name = "OPENING_TIME", length = 10)
    private String openingTime;

    @Column(name = "CLOSING_TIME", length = 10)
    private String closingTime;

    @Column(name = "IS_ACTIVE")
    private Integer isActive = 1;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<RestaurantTable> tables;

    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<MenuItem> menuItems;

    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY)
    private List<Booking> bookings;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.isActive == null) this.isActive = 1;
    }
}
