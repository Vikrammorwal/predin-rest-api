package com.predin.service;

import com.predin.dto.*;
import com.predin.model.*;
import com.predin.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RestaurantService {
    @Autowired private RestaurantRepository restRepo;
    @Autowired private UserRepository userRepo;

    public List<RestaurantResponse> getAllActive() {
        return restRepo.findByIsActive(1).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<RestaurantResponse> search(String kw) {
        return restRepo.searchRestaurants(kw).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public RestaurantResponse getById(Long id) { return toResponse(findById(id)); }

    public List<RestaurantResponse> getByOwner(String email) {
        User owner = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        return restRepo.findByOwner(owner).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public RestaurantResponse create(RestaurantRequest req, String ownerEmail) {
        User owner = userRepo.findByEmail(ownerEmail).orElseThrow(() -> new RuntimeException("Owner not found"));
        Restaurant r = Restaurant.builder()
            .owner(owner).name(req.getName()).cuisineType(req.getCuisineType())
            .address(req.getAddress()).city(req.getCity()).phone(req.getPhone())
            .email(req.getEmail()).description(req.getDescription())
            .openingTime(req.getOpeningTime()).closingTime(req.getClosingTime()).isActive(1).build();
        return toResponse(restRepo.save(r));
    }

    @Transactional
    public RestaurantResponse update(Long id, RestaurantRequest req, String ownerEmail) {

        Restaurant r = restRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        if (!r.getOwner().getEmail().equals(ownerEmail)) {
            throw new RuntimeException("Not your restaurant");
        }

        // Update only if value is not null (VERY IMPORTANT)
        if (req.getName() != null) r.setName(req.getName());
        if (req.getCuisineType() != null) r.setCuisineType(req.getCuisineType());
        if (req.getAddress() != null) r.setAddress(req.getAddress());
        if (req.getCity() != null) r.setCity(req.getCity());
        if (req.getPhone() != null) r.setPhone(req.getPhone());
        if (req.getEmail() != null) r.setEmail(req.getEmail());
        if (req.getDescription() != null) r.setDescription(req.getDescription());
        if (req.getOpeningTime() != null) r.setOpeningTime(req.getOpeningTime());
        if (req.getClosingTime() != null) r.setClosingTime(req.getClosingTime());

        // 🔥 FORCE UPDATE
        Restaurant updated = restRepo.saveAndFlush(r);

        return toResponse(updated);
    }

    public Restaurant findById(Long id) {
        return restRepo.findById(id).orElseThrow(() -> new RuntimeException("Restaurant not found: " + id));
    }

    public RestaurantResponse toResponse(Restaurant r) {
        return RestaurantResponse.builder()
            .restaurantId(r.getRestaurantId()).name(r.getName()).cuisineType(r.getCuisineType())
            .address(r.getAddress()).city(r.getCity()).phone(r.getPhone()).email(r.getEmail())
            .description(r.getDescription()).openingTime(r.getOpeningTime()).closingTime(r.getClosingTime())
            .isActive(r.getIsActive()).createdAt(r.getCreatedAt())
            .ownerId(r.getOwner().getUserId()).ownerName(r.getOwner().getFullName())
            .ownerEmail(r.getOwner().getEmail()).build();
    }
}
