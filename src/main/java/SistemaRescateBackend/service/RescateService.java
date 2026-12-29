package SistemaRescateBackend.service;

import SistemaRescateBackend.entity.Rescate;
import SistemaRescateBackend.repository.RescateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RescateService {

    private final RescateRepository rescateRepository;

    public RescateService(RescateRepository rescateRepository) {
        this.rescateRepository = rescateRepository;
    }

    // Listar todos los rescates
    public List<Rescate> listarRescates() {
        return rescateRepository.findAll();
    }

    // Buscar un rescate por su ID
    public Optional<Rescate> buscarPorId(Long id) {
        return rescateRepository.findById(id);
    }

    // Registrar un nuevo rescate
    public Rescate guardarRescate(Rescate rescate) {
        return rescateRepository.save(rescate);
    }

    // Actualizar un rescate existente
    public Optional<Rescate> actualizarRescate(Long id, Rescate datos) {
        return rescateRepository.findById(id).map(existente -> {
            existente.setTitulo(datos.getTitulo());
            existente.setDescripcion(datos.getDescripcion());
            existente.setCategoria(datos.getCategoria());
            existente.setUrgencia(datos.getUrgencia());
            existente.setEstado(datos.getEstado());

            return rescateRepository.save(existente);
        });
    }

    // Eliminar un rescate
    public void eliminarRescate(Long id) {
        rescateRepository.deleteById(id);
    }
}