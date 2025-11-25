package com.consultsapi.pweb.dtos;

import com.consultsapi.pweb.entities.Paciente;

public record PacienteListDTO(String nome, String email, String cpf) {
	public PacienteListDTO(Paciente p) { 
		this(p.getNome(), p.getEmail(), p.getCpf());
	}
	
	public PacienteListDTO(PacienteDTO p) { 
		this(p.nome(), p.email(), p.cpf());
	}
}
