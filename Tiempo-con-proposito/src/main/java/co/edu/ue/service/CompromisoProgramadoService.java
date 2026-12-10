package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.CompromisoProgramado;
import co.edu.ue.repository.CompromisoProgramadoRepository;

// Capa Service para CompromisoProgramado: logica de negocio y comunicacion con el repositorio
@Service
public class CompromisoProgramadoService {

    // Inyeccion del repositorio por constructor
    private final CompromisoProgramadoRepository repository;

    public CompromisoProgramadoService(CompromisoProgramadoRepository repository) {
        this.repository = repository;
    }

    // Consulta todos los compromisos programados (para GET)
    public List<CompromisoProgramado> listarCompromisosProgramados() {
        return repository.findAll();
    }

    public Optional<CompromisoProgramado> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public boolean existe(Integer id) {
        return repository.existsById(id);
    }

    // Guarda o actualiza un compromiso programado (para POST y PUT)
    public CompromisoProgramado guardarCompromisoProgramado(CompromisoProgramado compromiso) {
        return repository.save(compromiso);
    }

    // Elimina / da de baja un compromiso programado por id (para DELETE)
    public void eliminarCompromisoProgramado(Integer id) {
        repository.deleteById(id);
    }
}