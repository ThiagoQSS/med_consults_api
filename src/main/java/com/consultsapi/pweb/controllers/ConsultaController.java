package com.consultsapi.pweb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.consultsapi.pweb.dtos.ConsultaDTO;
import com.consultsapi.pweb.dtos.ConsultaFormDTO;
import com.consultsapi.pweb.services.ConsultaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {
	
	@Autowired
	private ConsultaService service;
	
	@PostMapping("/registrar")
	public ResponseEntity<ConsultaDTO> agendarConsulta(@Valid @RequestBody ConsultaFormDTO c) {
		var consulta = service.agendarConsulta(c);
		return ResponseEntity.ok(consulta);
	}
	
	@GetMapping
	public List<ConsultaDTO> listarConsultas() {
		return service.listarConsultas();
	}
}
