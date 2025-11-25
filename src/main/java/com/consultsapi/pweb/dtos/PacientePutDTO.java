package com.consultsapi.pweb.dtos;

import com.consultsapi.pweb.entities.Endereco;

public record PacientePutDTO(String nome, String telefone, Endereco endereco) {
	
}
