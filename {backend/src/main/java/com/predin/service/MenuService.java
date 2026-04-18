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
public class MenuService {
    @Autowired private MenuItemRepository menuRepo;
    @Autowired private RestaurantService restSvc;

    public List<MenuItemResponse> getAvailable(Long restId) {
        return menuRepo.findByRestaurantRestaurantIdAndIsAvailable(restId, 1)
            .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<MenuItemResponse> getAll(Long restId) {
        return menuRepo.findByRestaurantRestaurantId(restId)
            .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public MenuItemResponse create(Long restId, MenuItemRequest req, String ownerEmail) {
        Restaurant r = restSvc.findById(restId);
        if (!r.getOwner().getEmail().equals(ownerEmail)) throw new RuntimeException("Not your restaurant");
        MenuItem m = MenuItem.builder().restaurant(r).itemName(req.getItemName())
            .description(req.getDescription()).price(req.getPrice()).category(req.getCategory())
            .isVeg(req.getIsVeg() != null ? req.getIsVeg() : 1).isAvailable(1).build();
        return toResponse(menuRepo.save(m));
    }

    @Transactional
    public MenuItemResponse update(Long menuId, MenuItemRequest req, String ownerEmail) {
        MenuItem m = findById(menuId);
        if (!m.getRestaurant().getOwner().getEmail().equals(ownerEmail)) throw new RuntimeException("Not your restaurant");
        m.setItemName(req.getItemName()); m.setDescription(req.getDescription());
        m.setPrice(req.getPrice()); m.setCategory(req.getCategory());
        m.setIsVeg(req.getIsVeg()); m.setIsAvailable(req.getIsAvailable());
        return toResponse(menuRepo.save(m));
    }

    @Transactional
    public void delete(Long menuId, String ownerEmail) {
        MenuItem m = findById(menuId);
        if (!m.getRestaurant().getOwner().getEmail().equals(ownerEmail)) throw new RuntimeException("Not your restaurant");
        menuRepo.delete(m);
    }

    public MenuItem findById(Long id) {
        return menuRepo.findById(id).orElseThrow(() -> new RuntimeException("Menu item not found"));
    }

    public MenuItemResponse toResponse(MenuItem m) {
        return MenuItemResponse.builder().menuId(m.getMenuId()).itemName(m.getItemName())
            .description(m.getDescription()).price(m.getPrice()).category(m.getCategory())
            .isVeg(m.getIsVeg()).isAvailable(m.getIsAvailable())
            .restaurantId(m.getRestaurant().getRestaurantId()).restaurantName(m.getRestaurant().getName()).build();
    }
}
