package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.PerfilUsuario;
import co.edu.ue.repository.PerfilUsuarioRepository;

@Service
public class PerfilUsuarioService {
    private final PerfilUsuarioRepository repository;

    public PerfilUsuarioService(PerfilUsuarioRepository repository) {
        this.repository = repository;
    }

    public List<PerfilUsuario> listar() {
        return repository.findAll();
    }

    public Optional<PerfilUsuario> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public PerfilUsuario guardar(PerfilUsuario perfil) {
        return repository.save(perfil);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
