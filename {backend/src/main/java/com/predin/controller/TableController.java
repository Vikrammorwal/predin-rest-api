package com.predin.controller;
import com.predin.dto.*;
import com.predin.service.TableService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@CrossOrigin(origins="*")
public class TableController {
    @Autowired private TableService svc;

    @GetMapping("/api/restaurants/{id}/tables")
    public ResponseEntity<ApiResponse<List<TableResponse>>> getAll(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Tables fetched", svc.getAll(id)));
    }

    @GetMapping("/api/restaurants/{id}/tables/available")
    public ResponseEntity<ApiResponse<List<TableResponse>>> available(
            @PathVariable Long id,
            @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(ApiResponse.ok("Available tables", svc.getAvailable(id, date)));
    }

    @PostMapping("/api/owner/restaurants/{id}/tables")
    public ResponseEntity<ApiResponse<TableResponse>> add(@PathVariable Long id,
            @Valid @RequestBody TableRequest req, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Table added", svc.create(id, req, auth.getName())));
    }

    @PatchMapping("/api/owner/tables/{tableId}/status")
    public ResponseEntity<ApiResponse<TableResponse>> updateStatus(@PathVariable Long tableId,
            @RequestParam String status, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Status updated", svc.updateStatus(tableId, status, auth.getName())));
    }
}
