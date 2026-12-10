package co.edu.ue.entities;

import jakarta.persistence.*;

// Entidad PresupuestoDiario: mapea el presupuesto de minutos por dia
@Entity
@Table(name = "presupuesto_diario")
public class PresupuestoDiario {

    // Llave primaria autoincremental
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_presupuesto")
    private Integer idPresupuesto;

    // Relacion uno a uno con Dia: cada dia tiene su propio presupuesto unico (FK, UK id_dia)
    @ManyToOne
    @JoinColumn(name = "id_dia", nullable = false, unique = true)
    private Dia dia;

    // Total de minutos del dia
    @Column(name = "minutos_totales", nullable = false)
    private Integer minutosTotales;

    // Minutos dedicados al sueno
    @Column(name = "minutos_sueno", nullable = false)
    private Integer minutosSueno;

    // Minutos ya comprometidos
    @Column(name = "minutos_comprometidos", nullable = false)
    private Integer minutosComprometidos;

    // Minutos disponibles que quedan en el dia
    @Column(name = "minutos_disponibles", nullable = false)
    private Integer minutosDisponibles;

    // Fecha en que se actualizo el presupuesto diario
    @Column(name = "fecha_actualizacion", nullable = false)
    private String fechaActualizacion;

    // Constructor vacio requerido por JPA
    public PresupuestoDiario() {
    }

    // Getters y setters
    public Integer getIdPresupuesto() {
        return idPresupuesto;
    }

    public void setIdPresupuesto(Integer idPresupuesto) {
        this.idPresupuesto = idPresupuesto;
    }

    public Dia getDia() {
        return dia;
    }

    public void setDia(Dia dia) {
        this.dia = dia;
    }

    public Integer getMinutosTotales() {
        return minutosTotales;
    }

    public void setMinutosTotales(Integer minutosTotales) {
        this.minutosTotales = minutosTotales;
    }

    public Integer getMinutosSueno() {
        return minutosSueno;
    }

    public void setMinutosSueno(Integer minutosSueno) {
        this.minutosSueno = minutosSueno;
    }

    public Integer getMinutosComprometidos() {
        return minutosComprometidos;
    }

    public void setMinutosComprometidos(Integer minutosComprometidos) {
        this.minutosComprometidos = minutosComprometidos;
    }

    public Integer getMinutosDisponibles() {
        return minutosDisponibles;
    }

    public void setMinutosDisponibles(Integer minutosDisponibles) {
        this.minutosDisponibles = minutosDisponibles;
    }

    public String getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(String fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}