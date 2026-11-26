package com.example.LogiTrack.controller;


import com.example.LogiTrack.service.MovimientoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Tag(name = "Gestión de reporte", description = "API para consultar reportes")
@RestController
@RequestMapping("/api/reporte")
@RequiredArgsConstructor
public class ReporteController {

    private final MovimientoService movimientoService;

    @Operation(summary = "Cantidad movimientos", description = "Ve el total y cantidad de cada movimiento")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    @GetMapping("/movimientos")
    public ResponseEntity<Map<String, Long>> reportePorMovimientos(){
        return ResponseEntity.ok(movimientoService.obtenerReportePorMovimiento());
    }

}
