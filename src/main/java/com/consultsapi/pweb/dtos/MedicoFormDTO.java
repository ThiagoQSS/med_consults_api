package com.consultsapi.pweb.dtos;

import com.consultsapi.pweb.entities.Endereco;
import com.consultsapi.pweb.entities.Especialidade;
import com.consultsapi.pweb.entities.Medico;

public record MedicoFormDTO(String nome, String email, String telefone, String CRM, Especialidade especialidade, Endereco endereço) {
	public MedicoFormDTO(Medico m) {
		this(m.getNome(), m.getEmail(), m.getTelefone(), m.getCRM(), m.getEspecialidade(), m.getEndereco());
	}
}
