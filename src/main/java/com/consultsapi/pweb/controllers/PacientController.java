package com.consultsapi.pweb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.consultsapi.pweb.dtos.PacienteDTO;
import com.consultsapi.pweb.dtos.PacienteFormDTO;
import com.consultsapi.pweb.dtos.PacienteListDTO;
import com.consultsapi.pweb.dtos.PacientePutDTO;
import com.consultsapi.pweb.services.PacienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pacientes")
public class PacientController {
	
	@Autowired
	private PacienteService service;
	
	@GetMapping
	public List<PacienteListDTO> listarPacientes(@RequestParam int page) {
		Pageable pageable = PageRequest.of(page, 10);
		return service.listarPacientes(pageable);
	}
	
	@PostMapping("/registrar")
	public ResponseEntity<PacienteDTO> cadastrarPaciente(@RequestBody @Valid PacienteFormDTO p) {
		var paciente = service.cadastrarPaciente(p);
		return ResponseEntity.ok(paciente);
	}
	
	@PutMapping("/atualizar/{id}")
	public ResponseEntity<PacienteDTO> atualizarPaciente(@PathVariable Long id, @RequestBody @Valid PacientePutDTO p) {
		var paciente = service.atualizarPaciente(id, p);
		return ResponseEntity.ok(paciente);
	}
	
	@DeleteMapping("/deletar/{id}")
	public ResponseEntity<PacienteDTO> deletarPaciente(@PathVariable Long id) {
		var paciente = service.deletarPaciente(id);
		return ResponseEntity.ok(paciente);
	}
	
}
