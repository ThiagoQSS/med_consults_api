package com.consultsapi.pweb.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

@Entity
public class Consulta {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
    @JoinColumn(name = "paciente_id")
	private Paciente paciente;
	
	@ManyToOne
    @JoinColumn(name = "medico_id")
	private Medico medico;
	
	@Future
	@NotNull private LocalDateTime data;
	
	public Consulta() {
		super();
	}
	
	public Consulta(Paciente paciente, Medico medico, LocalDateTime data) {
		this.paciente = paciente;
		this.medico = medico;
		this.data = data;
	}
	
	public Long getId() {
		return this.id;
	}
	
	public Paciente getPaciente() {
		return paciente;
	}
	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}
	public Medico getMedico() {
		return medico;
	}
	public void setMedico(Medico medico) {
		this.medico = medico;
	}
	public LocalDateTime getData() {
		return data;
	}
	public void setData(LocalDateTime data) {
		this.data = data;
	}
	
}
