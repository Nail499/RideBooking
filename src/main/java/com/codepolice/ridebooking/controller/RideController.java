package com.codepolice.ridebooking.controller;

import com.codepolice.ridebooking.dto.RideRequestDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rides")
@Tag(name = "Ride Management", description = "Taksi sifarişi API-ləri")
public class RideController {

    @Operation(summary = "Sifaris Yarat")
    @ApiResponse(responseCode = "201", description = "Uğurla yaradıldı")
    @ApiResponse(responseCode = "400", description = "Validasiya xətası")
    @PostMapping
    public ResponseEntity<String> createRide(@Valid @RequestBody RideRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body("Sifaris qebul olundu.");
    }
}
