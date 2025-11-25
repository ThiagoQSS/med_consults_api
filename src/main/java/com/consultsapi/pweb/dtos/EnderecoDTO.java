package com.consultsapi.pweb.dtos;

import com.consultsapi.pweb.entities.Endereco;
import jakarta.validation.constraints.NotBlank;

public record EnderecoDTO(
		@NotBlank String logradouro, 
		@NotBlank String bairro, 
		@NotBlank String cidade, 
		@NotBlank String UF, 
		@NotBlank String CEP, 
		@NotBlank String numero, 
		@NotBlank String complemento
		) {
	
	public EnderecoDTO (Endereco e) {
		this(
			e.getLogradouro(),
			e.getBairro(),
			e.getCidade(),
			e.getUF(),
			e.getCEP(),
			e.getNumero(),
			e.getComplemento()
		);
	}
}
