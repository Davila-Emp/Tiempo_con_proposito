package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the evaluacion_actividad database table.
 * 
 */
@Entity
@Table(name="evaluacion_actividad")
@NamedQuery(name="EvaluacionActividad.findAll", query="SELECT e FROM EvaluacionActividad e")
public class EvaluacionActividad implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_evaluacion")
	private int idEvaluacion;

	@Column(name="fecha_evaluacion")
	private String fechaEvaluacion;

	private String observacion;

	//bi-directional many-to-one association to Actividad
	@ManyToOne
@JoinColumn(name="id_actividad")
	private Actividad actividad;

	//bi-directional many-to-one association to EstadoEvaluacion
	@ManyToOne
@JoinColumn(name="id_estado_evaluacion")
	private EstadoEvaluacion estadoEvaluacion;

	//bi-directional many-to-one association to MetaReduccion
	@OneToMany(mappedBy="evaluacionActividad")
	@JsonIgnore
	private List<MetaReduccion> metaReduccions;

	public EvaluacionActividad() {
	}

	public int getIdEvaluacion() {
		return this.idEvaluacion;
	}

	public void setIdEvaluacion(int idEvaluacion) {
		this.idEvaluacion = idEvaluacion;
	}

	public String getFechaEvaluacion() {
		return this.fechaEvaluacion;
	}

	public void setFechaEvaluacion(String fechaEvaluacion) {
		this.fechaEvaluacion = fechaEvaluacion;
	}

	public String getObservacion() {
		return this.observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public Actividad getActividad() {
		return this.actividad;
	}

	public void setActividad(Actividad actividad) {
		this.actividad = actividad;
	}

	public EstadoEvaluacion getEstadoEvaluacion() {
		return this.estadoEvaluacion;
	}

	public void setEstadoEvaluacion(EstadoEvaluacion estadoEvaluacion) {
		this.estadoEvaluacion = estadoEvaluacion;
	}

	public List<MetaReduccion> getMetaReduccions() {
		return this.metaReduccions;
	}

	public void setMetaReduccions(List<MetaReduccion> metaReduccions) {
		this.metaReduccions = metaReduccions;
	}

	public MetaReduccion addMetaReduccion(MetaReduccion metaReduccion) {
		getMetaReduccions().add(metaReduccion);
		metaReduccion.setEvaluacionActividad(this);

		return metaReduccion;
	}

	public MetaReduccion removeMetaReduccion(MetaReduccion metaReduccion) {
		getMetaReduccions().remove(metaReduccion);
		metaReduccion.setEvaluacionActividad(null);

		return metaReduccion;
	}

}