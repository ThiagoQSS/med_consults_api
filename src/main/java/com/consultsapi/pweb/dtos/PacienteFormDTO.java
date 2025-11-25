package com.consultsapi.pweb.dtos;
import com.consultsapi.pweb.entities.Endereco;

public record PacienteFormDTO(String nome, String email, String telefone, String cpf, Endereco endereco) {
	
}
