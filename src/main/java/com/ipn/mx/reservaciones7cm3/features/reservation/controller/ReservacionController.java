package com.ipn.mx.reservaciones7cm3.features.reservation.controller;

import com.ipn.mx.reservaciones7cm3.features.reservation.dto.CreateReservacionDTO;
import com.ipn.mx.reservaciones7cm3.features.reservation.dto.ReservacionDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservaciones")
@Tag(name = "Reservaciones", description = "Operaciones para la gestión de reservaciones por parte de los clientes y administradores")
public class ReservacionController {

    @Operation(summary = "Crear nueva reservación", description = "Genera una reservación bloqueando las fechas solicitadas para una habitación específica.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Reservación creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o fechas no disponibles"),
            @ApiResponse(responseCode = "404", description = "La habitación solicitada no existe")
    })
    @PostMapping
    public ResponseEntity<ReservacionDTO> createReservacion(@Valid @RequestBody CreateReservacionDTO dto) {
        // TODO: Implementar lógica del servicio
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @Operation(summary = "Consultar todas las reservaciones", description = "Obtiene el historial completo de reservaciones del sistema.")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    @GetMapping
    public ResponseEntity<List<ReservacionDTO>> getAllReservaciones() {
        // TODO: Implementar lógica del servicio
        return ResponseEntity.ok(null);
    }

    @Operation(summary = "Cancelar una reservación", description = "Cambia el estado de una reservación activa a cancelada, liberando la habitación.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reservación cancelada exitosamente"),
            @ApiResponse(responseCode = "404", description = "La reservación no existe")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelarReservacion(
            @Parameter(description = "ID de la reservación a cancelar", required = true, example = "1050")
            @PathVariable Long id) {
        // TODO: Implementar lógica del servicio
        return ResponseEntity.ok().build();
    }
}