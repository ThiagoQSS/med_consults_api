package com.consultsapi.pweb.dtos;

import java.time.LocalDateTime;

import com.consultsapi.pweb.entities.Consulta;
import com.consultsapi.pweb.entities.Medico;
import com.consultsapi.pweb.entities.Paciente;

public record ConsultaDTO(Long id, Paciente paciente, Medico medico, LocalDateTime data) {
	public ConsultaDTO(Consulta c) {
		this(c.getId(), c.getPaciente(), c.getMedico(), c.getData());
	}
}
