package com.consultsapi.pweb.entities;

import org.hibernate.annotations.SQLRestriction;

import com.consultsapi.pweb.dtos.PacienteFormDTO;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Entity
@SQLRestriction("ativo = true")
public class Paciente {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@NotNull private String nome;
	@NotNull private String email;	
	@NotNull private String telefone;
	@NotNull private String cpf;
	@Embedded private Endereco endereco;
	private boolean ativo = true;
	
	public Paciente() {
		super();
	}
	
	public Paciente(@Valid PacienteFormDTO p) {
		this.nome = p.nome();
		this.email = p.email();
		this.telefone = p.telefone();
		this.cpf = p.cpf();
		this.endereco = p.endereco();
	}	

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public Endereco getEndereco() {
		return endereco;
	}

	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}

	public Long getId() {
		return this.id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
	
}
