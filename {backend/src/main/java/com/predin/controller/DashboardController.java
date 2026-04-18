package com.predin.controller;
import com.predin.dto.*;
import com.predin.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/owner")
@CrossOrigin(origins="*")
public class DashboardController {
    @Autowired private DashboardService svc;

    @GetMapping("/restaurants/{restId}/dashboard")
    public ResponseEntity<ApiResponse<DashboardResponse>> dashboard(@PathVariable Long restId, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Dashboard ready", svc.getDashboard(restId, auth.getName())));
    }
}
