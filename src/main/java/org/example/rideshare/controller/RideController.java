package org.example.rideshare.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.dto.RideResponse;
import org.example.rideshare.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @PostMapping("/rides")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<RideResponse> createRide(@Valid @RequestBody CreateRideRequest request,
            Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(rideService.createRide(request, username));
    }

    @GetMapping("/user/rides")
    public ResponseEntity<List<RideResponse>> getUserRides(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(rideService.getUserRides(username));
    }

    @PostMapping("/rides/{rideId}/complete")
    public ResponseEntity<RideResponse> completeRide(@PathVariable String rideId,
            Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(rideService.completeRide(rideId, username));
    }
}
