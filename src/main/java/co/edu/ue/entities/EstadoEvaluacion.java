package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the estado_evaluacion database table.
 * 
 */
@Entity
@Table(name="estado_evaluacion")
@NamedQuery(name="EstadoEvaluacion.findAll", query="SELECT e FROM EstadoEvaluacion e")
public class EstadoEvaluacion implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_estado_evaluacion")
	private int idEstadoEvaluacion;

	private String descripcion;

	private String nombre;

	//bi-directional many-to-one association to EvaluacionActividad
	@OneToMany(mappedBy="estadoEvaluacion")
	@JsonIgnore
	private List<EvaluacionActividad> evaluacionActividads;

	public EstadoEvaluacion() {
	}

	public int getIdEstadoEvaluacion() {
		return this.idEstadoEvaluacion;
	}

	public void setIdEstadoEvaluacion(int idEstadoEvaluacion) {
		this.idEstadoEvaluacion = idEstadoEvaluacion;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<EvaluacionActividad> getEvaluacionActividads() {
		return this.evaluacionActividads;
	}

	public void setEvaluacionActividads(List<EvaluacionActividad> evaluacionActividads) {
		this.evaluacionActividads = evaluacionActividads;
	}

	public EvaluacionActividad addEvaluacionActividad(EvaluacionActividad evaluacionActividad) {
		getEvaluacionActividads().add(evaluacionActividad);
		evaluacionActividad.setEstadoEvaluacion(this);

		return evaluacionActividad;
	}

	public EvaluacionActividad removeEvaluacionActividad(EvaluacionActividad evaluacionActividad) {
		getEvaluacionActividads().remove(evaluacionActividad);
		evaluacionActividad.setEstadoEvaluacion(null);

		return evaluacionActividad;
	}

}