package com.consultsapi.pweb.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.consultsapi.pweb.dtos.ConsultaDTO;
import com.consultsapi.pweb.dtos.ConsultaFormDTO;
import com.consultsapi.pweb.entities.Consulta;
import com.consultsapi.pweb.entities.Medico;
import com.consultsapi.pweb.entities.Paciente;
import com.consultsapi.pweb.repositories.ConsultaRepository;
import com.consultsapi.pweb.repositories.MedicoRepository;
import com.consultsapi.pweb.repositories.PacienteRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Service
public class ConsultaService {

	@Autowired private ConsultaRepository consultaRepo;
	@Autowired private PacienteRepository pacienteRepo;
	@Autowired private MedicoRepository medicoRepo;
	
	@Transactional
	public ConsultaDTO agendarConsulta(@Valid ConsultaFormDTO c) {
		Medico medico = medicoRepo.findById(c.medicoId()).orElseThrow();
		Paciente paciente = pacienteRepo.findById(c.pacienteId()).orElseThrow();
		Consulta consulta = new Consulta(paciente, medico, c.data());
		
		consultaRepo.save(consulta);
		return new ConsultaDTO(consulta);
	}

	public List<ConsultaDTO> listarConsultas() {
		return consultaRepo.findAll().stream().map(ConsultaDTO::new).toList();
	}
	
}
