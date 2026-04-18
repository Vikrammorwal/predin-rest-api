package com.predin.service;

import com.predin.dto.*;
import com.predin.model.*;
import com.predin.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TableService {
    @Autowired private TableRepository tableRepo;
    @Autowired private RestaurantService restSvc;

    public List<TableResponse> getAll(Long restId) {
        return tableRepo.findByRestaurantRestaurantId(restId).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<TableResponse> getAvailable(Long restId, LocalDate date) {
        return tableRepo.findAvailableTables(restId, date).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public TableResponse create(Long restId, TableRequest req, String ownerEmail) {
        Restaurant r = restSvc.findById(restId);
        if (!r.getOwner().getEmail().equals(ownerEmail)) throw new RuntimeException("Not your restaurant");
        RestaurantTable t = RestaurantTable.builder()
            .restaurant(r).tableNumber(req.getTableNumber()).capacity(req.getCapacity()).status("AVAILABLE").build();
        return toResponse(tableRepo.save(t));
    }

    @Transactional
    public TableResponse updateStatus(Long tableId, String status, String ownerEmail) {
        RestaurantTable t = findById(tableId);
        if (!t.getRestaurant().getOwner().getEmail().equals(ownerEmail)) throw new RuntimeException("Not your restaurant");
        t.setStatus(status);
        return toResponse(tableRepo.save(t));
    }

    public RestaurantTable findById(Long id) {
        return tableRepo.findById(id).orElseThrow(() -> new RuntimeException("Table not found"));
    }

    public TableResponse toResponse(RestaurantTable t) {
        return TableResponse.builder().tableId(t.getTableId()).tableNumber(t.getTableNumber())
            .capacity(t.getCapacity()).status(t.getStatus())
            .restaurantId(t.getRestaurant().getRestaurantId()).restaurantName(t.getRestaurant().getName()).build();
    }
}
