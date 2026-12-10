package co.edu.ue.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.ue.entities.Categoria;

public interface Categoriajpa extends JpaRepository<Categoria, Integer> {
}
