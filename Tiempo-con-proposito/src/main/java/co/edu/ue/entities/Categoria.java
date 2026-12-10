package co.edu.ue.entities;

import jakarta.persistence.*;

// Aqui mapeamos la entidad Categoria con la tabla categoria en MySQL usando JPA
@Entity
@Table(name = "categoria")
public class Categoria {

    // Llave primaria y autoincremental, tal como lo manejamos en las entidades
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Long idCategoria;

    // Nombre unico de la categoria
    @Column(name = "nombre", nullable = false, unique = true)
    private String nombre;

    // Descripcion de lo que representa la categoria
    @Column(name = "descripcion")
    private String descripcion;

    // Color asignado a la categoria
    @Column(name = "color")
    private String color;

    // Estado para saber si esta activa o darla de baja
    @Column(name = "estado", nullable = false)
    private Boolean estado;

    // Constructor vacio que necesita JPA para instanciar la entidad
    public Categoria() {
    }

    // Getters y setters para acceder y modificar los atributos
    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}