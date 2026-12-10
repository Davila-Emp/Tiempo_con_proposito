package co.edu.ue.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.ue.entities.PresupuestoDiario;

public interface PresupuestoDiariojpa extends JpaRepository<PresupuestoDiario, Integer> {
}
