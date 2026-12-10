package co.edu.ue.entities;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the compromiso_programado database table.
 * 
 */
@Entity
@Table(name="compromiso_programado")
@NamedQuery(name="CompromisoProgramado.findAll", query="SELECT c FROM CompromisoProgramado c")
public class CompromisoProgramado implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_compromiso_programado")
	private int idCompromisoProgramado;

	@Column(name="hora_fin")
	private String horaFin;

	@Column(name="hora_inicio")
	private String horaInicio;

	private String observacion;

	//bi-directional many-to-one association to CompromisoFijo
	@ManyToOne
@JoinColumn(name="id_compromiso")
	private CompromisoFijo compromisoFijo;

	//bi-directional many-to-one association to Dia
	@ManyToOne
@JoinColumn(name="id_dia")
	private Dia dia;

	public CompromisoProgramado() {
	}

	public int getIdCompromisoProgramado() {
		return this.idCompromisoProgramado;
	}

	public void setIdCompromisoProgramado(int idCompromisoProgramado) {
		this.idCompromisoProgramado = idCompromisoProgramado;
	}

	public String getHoraFin() {
		return this.horaFin;
	}

	public void setHoraFin(String horaFin) {
		this.horaFin = horaFin;
	}

	public String getHoraInicio() {
		return this.horaInicio;
	}

	public void setHoraInicio(String horaInicio) {
		this.horaInicio = horaInicio;
	}

	public String getObservacion() {
		return this.observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public CompromisoFijo getCompromisoFijo() {
		return this.compromisoFijo;
	}

	public void setCompromisoFijo(CompromisoFijo compromisoFijo) {
		this.compromisoFijo = compromisoFijo;
	}

	public Dia getDia() {
		return this.dia;
	}

	public void setDia(Dia dia) {
		this.dia = dia;
	}

}