package com.consultsapi.pweb.services;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.consultsapi.pweb.dtos.PacienteDTO;
import com.consultsapi.pweb.dtos.PacienteFormDTO;
import com.consultsapi.pweb.dtos.PacienteListDTO;
import com.consultsapi.pweb.dtos.PacientePutDTO;
import com.consultsapi.pweb.entities.Paciente;
import com.consultsapi.pweb.repositories.PacienteRepository;

import jakarta.validation.Valid;

@Service
public class PacienteService {
	@Autowired
	private PacienteRepository repository;

	public PacienteDTO cadastrarPaciente(@Valid PacienteFormDTO p) {
		var paciente = new Paciente(p);
		repository.save(paciente);
		return new PacienteDTO(paciente);
	}

	public List<PacienteListDTO> listarPacientes(Pageable pageable) {
		return repository.findAll(pageable).stream().sorted(Comparator.comparing(Paciente::getNome)).map(PacienteListDTO::new).toList(); 
	}

	public PacienteDTO atualizarPaciente(Long id, @Valid PacientePutDTO p) {
		var paciente = repository.getReferenceById(id);
		paciente.setEndereco(p.endereco());
		paciente.setNome(p.nome());
		paciente.setTelefone(p.telefone());
		repository.save(paciente);
		return new PacienteDTO(paciente);
	}

	public PacienteDTO deletarPaciente(Long id) {
		var paciente = repository.getReferenceById(id);
		paciente.setAtivo(false);
		repository.save(paciente);
		return new PacienteDTO(paciente);
	}
	
}
