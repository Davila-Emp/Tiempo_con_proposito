package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.PresupuestoDiario;
import co.edu.ue.repository.PresupuestoDiarioRepository;

// Capa Service para PresupuestoDiario: logica de negocio y comunicacion con el repositorio
@Service
public class PresupuestoDiarioService {

    // Inyeccion del repositorio por constructor
    private final PresupuestoDiarioRepository repository;

    public PresupuestoDiarioService(PresupuestoDiarioRepository repository) {
        this.repository = repository;
    }

    // Consulta todos los presupuestos diarios
    public List<PresupuestoDiario> listarPresupuestosDiarios() {
        return repository.findAll();
    }

    public Optional<PresupuestoDiario> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public boolean existe(Integer id) {
        return repository.existsById(id);
    }

    // Guarda o actualiza un presupuesto diario
    public PresupuestoDiario guardarPresupuestoDiario(PresupuestoDiario presupuesto) {
        return repository.save(presupuesto);
    }

    // Elimina un presupuesto diario por id
    public void eliminarPresupuestoDiario(Integer id) {
        repository.deleteById(id);
    }
}
