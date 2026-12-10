package co.edu.ue.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_revision_prioridad")
public class DetalleRevisionPrioridad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_detalle;

    private Integer id_revision;
    private Integer id_prioridad;
    private Integer minutos_planeados;
    private Integer minutos_ejecutados;
    private Integer porcentaje_cumplimiento;
    private String observacion;

    public Integer getId_detalle() {
        return id_detalle;
    }

    public void setId_detalle(Integer id_detalle) {
        this.id_detalle = id_detalle;
    }

    public Integer getId_revision() {
        return id_revision;
    }

    public void setId_revision(Integer id_revision) {
        this.id_revision = id_revision;
    }

    public Integer getId_prioridad() {
        return id_prioridad;
    }

    public void setId_prioridad(Integer id_prioridad) {
        this.id_prioridad = id_prioridad;
    }

    public Integer getMinutos_planeados() {
        return minutos_planeados;
    }

    public void setMinutos_planeados(Integer minutos_planeados) {
        this.minutos_planeados = minutos_planeados;
    }

    public Integer getMinutos_ejecutados() {
        return minutos_ejecutados;
    }

    public void setMinutos_ejecutados(Integer minutos_ejecutados) {
        this.minutos_ejecutados = minutos_ejecutados;
    }

    public Integer getPorcentaje_cumplimiento() {
        return porcentaje_cumplimiento;
    }

    public void setPorcentaje_cumplimiento(Integer porcentaje_cumplimiento) {
        this.porcentaje_cumplimiento = porcentaje_cumplimiento;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}