package com.consultsapi.pweb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.consultsapi.pweb.dtos.MedicoDTO;
import com.consultsapi.pweb.dtos.MedicoFormDTO;
import com.consultsapi.pweb.dtos.MedicoListDTO;
import com.consultsapi.pweb.dtos.MedicoPutDTO;
import com.consultsapi.pweb.services.MedicoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/medicos")
public class MedicoController {
	
	@Autowired
	private MedicoService service;
	
	@PostMapping("/registrar")
	public ResponseEntity<MedicoDTO> cadastrarMedico(@RequestBody @Valid MedicoFormDTO m) {
		var medico = service.cadastrarMedico(m);
		return ResponseEntity.ok(medico);
	}

	@GetMapping
	public List<MedicoListDTO> listarMedicos(@RequestParam int page) {
		Pageable pageable = PageRequest.of(page, 10);
		return service.listarMedicos(pageable);
	}
	
	@PostMapping("/atualizar/{id}")
	public ResponseEntity<MedicoDTO> atualizarMedico(@PathVariable Long id, @RequestBody @Valid MedicoPutDTO m) {
		var medico = service.atualizarMedico(id, m);
		return ResponseEntity.ok(medico);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<MedicoDTO> deletarMedico(@PathVariable Long id) {
		var medico = service.deletarMedico(id);
		return ResponseEntity.ok(medico);
	}
	
}
