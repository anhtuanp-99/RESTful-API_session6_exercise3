package com.tuan.parking.controller;

import com.tuan.parking.common.ApiResponse;
import com.tuan.parking.dto.request.TicketRequest;
import com.tuan.parking.dto.response.TicketResponse;
import com.tuan.parking.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingService parkingService;

    /**
     * POST /api/v1/tickets/check-in
     * Xe vào bãi.
     */
    @PostMapping("/check-in")
    public ResponseEntity<ApiResponse<TicketResponse>> checkIn(@RequestBody TicketRequest request) {
        try {
            TicketResponse ticket = parkingService.checkIn(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(ticket, "Xe vào bãi thành công"));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * PUT /api/v1/tickets/check-out/{vehicleId}
     * Xe ra bãi.
     */
    @PutMapping("/check-out/{vehicleId}")
    public ResponseEntity<ApiResponse<TicketResponse>> checkOut(@PathVariable Long vehicleId) {
        try {
            TicketResponse ticket = parkingService.checkOut(vehicleId);
            return ResponseEntity.ok(ApiResponse.success(ticket, "Xe ra bãi thành công"));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}