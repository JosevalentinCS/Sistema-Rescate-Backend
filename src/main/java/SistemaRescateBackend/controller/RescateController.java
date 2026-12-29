package SistemaRescateBackend.controller;

import SistemaRescateBackend.entity.Rescate;
import SistemaRescateBackend.service.RescateService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rescates")
@CrossOrigin(origins = "http://localhost:4200")
public class RescateController {

    private final RescateService rescateService;

    public RescateController(RescateService rescateService) {
        this.rescateService = rescateService;
    }

    // Consultar todos los rescates
    @GetMapping
    public List<Rescate> listarRescates() {
        return rescateService.listarRescates();
    }

    // Consultar un rescate por ID
    @GetMapping("/{id}")
    public ResponseEntity<Rescate> buscarPorId(@PathVariable Long id) {
        return rescateService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Registrar un rescate
    @PostMapping
    public ResponseEntity<Rescate> guardarRescate(
            @RequestBody Rescate rescate) {

        Rescate nuevo = rescateService.guardarRescate(rescate);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // Actualizar un rescate
    @PutMapping("/{id}")
    public ResponseEntity<Rescate> actualizarRescate(
            @PathVariable Long id,
            @RequestBody Rescate rescate) {

        return rescateService.actualizarRescate(id, rescate)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar un rescate
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRescate(@PathVariable Long id) {

        if (rescateService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        rescateService.eliminarRescate(id);

        return ResponseEntity.noContent().build();
    }
}