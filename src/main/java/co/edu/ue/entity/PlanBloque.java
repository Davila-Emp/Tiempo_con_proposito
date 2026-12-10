package co.edu.ue.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "plan_bloque")
public class PlanBloque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_bloque;

    private Integer id_dia;
    private Integer id_prioridad;
    private Integer id_categoria;
    private String nombre;
    private String hora_inicio;
    private String hora_fin;
    private String estado;

    public Integer getId_bloque() {
        return id_bloque;
    }

    public void setId_bloque(Integer id_bloque) {
        this.id_bloque = id_bloque;
    }

    public Integer getId_dia() {
        return id_dia;
    }

    public void setId_dia(Integer id_dia) {
        this.id_dia = id_dia;
    }

    public Integer getId_prioridad() {
        return id_prioridad;
    }

    public void setId_prioridad(Integer id_prioridad) {
        this.id_prioridad = id_prioridad;
    }

    public Integer getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(Integer id_categoria) {
        this.id_categoria = id_categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getHora_inicio() {
        return hora_inicio;
    }

    public void setHora_inicio(String hora_inicio) {
        this.hora_inicio = hora_inicio;
    }

    public String getHora_fin() {
        return hora_fin;
    }

    public void setHora_fin(String hora_fin) {
        this.hora_fin = hora_fin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}