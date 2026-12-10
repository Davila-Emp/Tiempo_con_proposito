package co.edu.ue.entities;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the meta_reduccion database table.
 * 
 */
@Entity
@Table(name="meta_reduccion")
@NamedQuery(name="MetaReduccion.findAll", query="SELECT m FROM MetaReduccion m")
public class MetaReduccion implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_meta")
	private int idMeta;

	private String estado;

	@Column(name="fecha_limite")
	private String fechaLimite;

	@Column(name="minutos_actuales")
	private int minutosActuales;

	@Column(name="minutos_objetivo")
	private int minutosObjetivo;

	//bi-directional many-to-one association to EvaluacionActividad
	@ManyToOne
@JoinColumn(name="id_evaluacion")
	private EvaluacionActividad evaluacionActividad;

	public MetaReduccion() {
	}

	public int getIdMeta() {
		return this.idMeta;
	}

	public void setIdMeta(int idMeta) {
		this.idMeta = idMeta;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getFechaLimite() {
		return this.fechaLimite;
	}

	public void setFechaLimite(String fechaLimite) {
		this.fechaLimite = fechaLimite;
	}

	public int getMinutosActuales() {
		return this.minutosActuales;
	}

	public void setMinutosActuales(int minutosActuales) {
		this.minutosActuales = minutosActuales;
	}

	public int getMinutosObjetivo() {
		return this.minutosObjetivo;
	}

	public void setMinutosObjetivo(int minutosObjetivo) {
		this.minutosObjetivo = minutosObjetivo;
	}

	public EvaluacionActividad getEvaluacionActividad() {
		return this.evaluacionActividad;
	}

	public void setEvaluacionActividad(EvaluacionActividad evaluacionActividad) {
		this.evaluacionActividad = evaluacionActividad;
	}

}