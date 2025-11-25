package com.consultsapi.pweb.dtos;

import com.consultsapi.pweb.entities.Endereco;
import com.consultsapi.pweb.entities.Paciente;

public record PacienteDTO(Long id, String nome, String email, String telefone, String cpf, Endereco endereco) {
	
	public PacienteDTO(Paciente p) {
		this(p.getId(), p.getNome(), p.getEmail(), p.getTelefone(), p.getCpf(), p.getEndereco());
	}
	
}
