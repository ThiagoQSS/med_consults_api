package com.consultsapi.pweb.dtos;

import com.consultsapi.pweb.entities.Especialidade;
import com.consultsapi.pweb.entities.Medico;

public record MedicoListDTO(String nome, String email, String CRM, Especialidade especialidade) {
	public MedicoListDTO(Medico m) {
		this(m.getNome(), m.getEmail(), m.getCRM(), m.getEspecialidade());
	}
	
	public MedicoListDTO(MedicoDTO m) {
		this(m.nome(), m.email(), m.CRM(), m.especialidade());
	}
}
