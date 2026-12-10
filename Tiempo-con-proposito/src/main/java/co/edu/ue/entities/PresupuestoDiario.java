package co.edu.ue.entities;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the presupuesto_diario database table.
 * 
 */
@Entity
@Table(name="presupuesto_diario")
@NamedQuery(name="PresupuestoDiario.findAll", query="SELECT p FROM PresupuestoDiario p")
public class PresupuestoDiario implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_presupuesto")
	private int idPresupuesto;

	@Column(name="fecha_actualizacion")
	private String fechaActualizacion;

	@Column(name="minutos_comprometidos")
	private int minutosComprometidos;

	@Column(name="minutos_disponibles")
	private int minutosDisponibles;

	@Column(name="minutos_sueno")
	private int minutosSueno;

	@Column(name="minutos_totales")
	private int minutosTotales;

	//bi-directional many-to-one association to Dia
	@ManyToOne
@JoinColumn(name="id_dia")
	private Dia dia;

	public PresupuestoDiario() {
	}

	public int getIdPresupuesto() {
		return this.idPresupuesto;
	}

	public void setIdPresupuesto(int idPresupuesto) {
		this.idPresupuesto = idPresupuesto;
	}

	public String getFechaActualizacion() {
		return this.fechaActualizacion;
	}

	public void setFechaActualizacion(String fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}

	public int getMinutosComprometidos() {
		return this.minutosComprometidos;
	}

	public void setMinutosComprometidos(int minutosComprometidos) {
		this.minutosComprometidos = minutosComprometidos;
	}

	public int getMinutosDisponibles() {
		return this.minutosDisponibles;
	}

	public void setMinutosDisponibles(int minutosDisponibles) {
		this.minutosDisponibles = minutosDisponibles;
	}

	public int getMinutosSueno() {
		return this.minutosSueno;
	}

	public void setMinutosSueno(int minutosSueno) {
		this.minutosSueno = minutosSueno;
	}

	public int getMinutosTotales() {
		return this.minutosTotales;
	}

	public void setMinutosTotales(int minutosTotales) {
		this.minutosTotales = minutosTotales;
	}

	public Dia getDia() {
		return this.dia;
	}

	public void setDia(Dia dia) {
		this.dia = dia;
	}

}