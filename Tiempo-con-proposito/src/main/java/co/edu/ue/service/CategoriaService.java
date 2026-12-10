package co.edu.ue.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import co.edu.ue.entities.Categoria;
import co.edu.ue.repository.CategoriaRepository;

// Capa Service para Categoria: logica de negocio y comunicacion con el repositorio
@Service
public class CategoriaService {

    // Inyeccion del repositorio por constructor
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    // Consulta todas las categorias (GET)
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> buscarPorId(Integer id) {
        return categoriaRepository.findById(id);
    }

    public boolean existe(Integer id) {
        return categoriaRepository.existsById(id);
    }

    // Guarda o actualiza una categoria segun el cuerpo recibido (POST y PUT)
    public Categoria guardarCategoria(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    // Da de baja / elimina una categoria por su id (DELETE)
    public void darDeBajaCategoria(Integer id) {
        categoriaRepository.deleteById(id);
    }
}