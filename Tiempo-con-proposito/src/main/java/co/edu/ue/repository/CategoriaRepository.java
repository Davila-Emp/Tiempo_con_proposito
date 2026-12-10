package co.edu.ue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.edu.ue.entities.Categoria;

// Marcamos con @Repository para que Spring lo registre como bean de acceso a datos
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    // Al extender JpaRepository ya tenemos findAll, findById, save, deleteById, etc.
}