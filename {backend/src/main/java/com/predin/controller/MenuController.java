package com.predin.controller;
import com.predin.dto.*;
import com.predin.service.MenuService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins="*")
public class MenuController {
    @Autowired private MenuService svc;

    @GetMapping("/api/restaurants/{id}/menu")
    public ResponseEntity<ApiResponse<List<MenuItemResponse>>> getPublic(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Menu fetched", svc.getAvailable(id)));
    }

    @GetMapping("/api/owner/restaurants/{id}/menu")
    public ResponseEntity<ApiResponse<List<MenuItemResponse>>> getFull(@PathVariable Long id, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Full menu", svc.getAll(id)));
    }

    @PostMapping("/api/owner/restaurants/{id}/menu")
    public ResponseEntity<ApiResponse<MenuItemResponse>> add(@PathVariable Long id,
            @Valid @RequestBody MenuItemRequest req, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Item added", svc.create(id, req, auth.getName())));
    }

    @PutMapping("/api/owner/menu/{menuId}")
    public ResponseEntity<ApiResponse<MenuItemResponse>> update(@PathVariable Long menuId,
            @Valid @RequestBody MenuItemRequest req, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Item updated", svc.update(menuId, req, auth.getName())));
    }

    @DeleteMapping("/api/owner/menu/{menuId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long menuId, Authentication auth) {
        svc.delete(menuId, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok("Item deleted"));
    }
}
