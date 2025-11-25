package com.consultsapi.pweb.entities;

import org.hibernate.annotations.SQLRestriction;

import com.consultsapi.pweb.dtos.MedicoFormDTO;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Entity
@SQLRestriction("ativo = true")
public class Medico {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@NotNull private String nome;
	@NotNull private String email;
	@NotNull private String telefone;
	@NotNull private String CRM;
	@Enumerated @NotNull private Especialidade especialidade;
	@NotNull private Endereco endereco;
	private boolean ativo = true;
	
	public Medico() {
		super();
	}
	
	public Medico(@Valid MedicoFormDTO m) {
		this.nome = m.nome();
		this.email = m.email();
		this.telefone =  m.telefone();
		this.CRM = m.CRM();
		this.especialidade = m.especialidade();
		this.endereco = m.endereço();
	}
	
	public Long getId() {
		return this.id;
	}
	public void setId(Long id) {
		this.id = id;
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
	
	public String getCRM() {
		return CRM;
	}
	public void setCRM(String cRM) {
		CRM = cRM;
	}
	
	public Especialidade getEspecialidade() {
		return especialidade;
	}
	public void setEspecialidade(Especialidade especialidade) {
		this.especialidade = especialidade;
	}
	
	public Endereco getEndereco() {
		return endereco;
	}
	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}

	public boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}
	
	
	
}
