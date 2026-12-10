package co.edu.ue.entities;

import jakarta.persistence.*;

// Entidad CompromisoProgramado: mapea la tabla compromiso_programado y sus relaciones
@Entity
@Table(name = "compromiso_programado")
public class CompromisoProgramado {

    // Llave primaria autoincremental
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_compromiso_programado")
    private Integer idCompromisoProgramado;

    // Muchos compromisos programados pueden pertenecer a un compromiso fijo (FK id_compromiso)
    @ManyToOne
    @JoinColumn(name = "id_compromiso", nullable = false)
    private CompromisoFijo compromiso;

    // Muchos compromisos programados pueden darse en un mismo dia (FK id_dia)
    @ManyToOne
    @JoinColumn(name = "id_dia", nullable = false)
    private Dia dia;

    // Hora de inicio programada
    @Column(name = "hora_inicio", nullable = false)
    private String horaInicio;

    // Hora de fin programada
    @Column(name = "hora_fin", nullable = false)
    private String horaFin;

    // Observacion adicional del compromiso
    @Column(name = "observacion")
    private String observacion;

    // Constructor vacio requerido por JPA
    public CompromisoProgramado() {
    }

    // Getters y setters
    public Integer getIdCompromisoProgramado() {
        return idCompromisoProgramado;
    }

    public void setIdCompromisoProgramado(Integer idCompromisoProgramado) {
        this.idCompromisoProgramado = idCompromisoProgramado;
    }

    public CompromisoFijo getCompromiso() {
        return compromiso;
    }

    public void setCompromiso(CompromisoFijo compromiso) {
        this.compromiso = compromiso;
    }

    public Dia getDia() {
        return dia;
    }

    public void setDia(Dia dia) {
        this.dia = dia;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}