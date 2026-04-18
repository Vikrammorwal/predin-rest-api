package com.predin.controller;
import com.predin.dto.*;
import com.predin.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins="*")
public class RestaurantController {
    @Autowired private RestaurantService svc;

    @GetMapping("/api/restaurants")
    public ResponseEntity<ApiResponse<List<RestaurantResponse>>> getAll(@RequestParam(required=false) String search) {
        var list = (search!=null && !search.isBlank()) ? svc.search(search) : svc.getAllActive();
        return ResponseEntity.ok(ApiResponse.ok("Restaurants fetched", list));
    }

    @GetMapping("/api/restaurants/{id}")
    public ResponseEntity<ApiResponse<RestaurantResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Found", svc.getById(id)));
    }

    @GetMapping("/api/owner/restaurants")
    public ResponseEntity<ApiResponse<List<RestaurantResponse>>> mine(Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Your restaurants", svc.getByOwner(auth.getName())));
    }

    @PostMapping("/api/owner/restaurants")
    public ResponseEntity<ApiResponse<RestaurantResponse>> create(@Valid @RequestBody RestaurantRequest req, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Restaurant created", svc.create(req, auth.getName())));
    }

    @PutMapping("/api/owner/restaurants/{id}")
    public ResponseEntity<ApiResponse<RestaurantResponse>> update(@PathVariable Long id, @Valid @RequestBody RestaurantRequest req, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Restaurant updated", svc.update(id, req, auth.getName())));
    }
}
