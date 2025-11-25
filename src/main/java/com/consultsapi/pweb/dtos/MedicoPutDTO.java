package com.consultsapi.pweb.dtos;

import com.consultsapi.pweb.entities.Endereco;
import com.consultsapi.pweb.entities.Especialidade;

public record MedicoPutDTO(String nome, String telefone, Endereco endereço) {

}
