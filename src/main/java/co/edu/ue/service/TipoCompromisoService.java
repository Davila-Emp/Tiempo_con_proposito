package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.TipoCompromiso;
import co.edu.ue.repository.TipoCompromisoRepository;

@Service
public class TipoCompromisoService {
    private final TipoCompromisoRepository repository;

    public TipoCompromisoService(TipoCompromisoRepository repository) {
        this.repository = repository;
    }

    public List<TipoCompromiso> listar() {
        return repository.findAll();
    }

    public Optional<TipoCompromiso> buscarPorId(int id) {
        return repository.findById(id);
    }

    public boolean existe(int id) {
        return repository.existsById(id);
    }

    public TipoCompromiso guardar(TipoCompromiso tipoCompromiso) {
        return repository.save(tipoCompromiso);
    }

    public void eliminar(int id) {
        repository.deleteById(id);
    }
}
