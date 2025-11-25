package com.consultsapi.pweb.services;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.consultsapi.pweb.dtos.MedicoDTO;
import com.consultsapi.pweb.dtos.MedicoFormDTO;
import com.consultsapi.pweb.dtos.MedicoListDTO;
import com.consultsapi.pweb.dtos.MedicoPutDTO;
import com.consultsapi.pweb.entities.Medico;
import com.consultsapi.pweb.repositories.MedicoRepository;

import jakarta.validation.Valid;

@Service
public class MedicoService {

	@Autowired
	MedicoRepository repository;
	
	public MedicoDTO cadastrarMedico(@Valid MedicoFormDTO m) {
		var medico = new Medico(m);
		repository.save(medico);
		return new MedicoDTO(medico);
	}

	public List<MedicoListDTO> listarMedicos(Pageable page) {
		var lista = repository.findAll(page).stream().sorted(Comparator.comparing(Medico::getNome)).map(MedicoListDTO::new).toList();
		return lista;
	}

	public MedicoDTO atualizarMedico(Long id, @Valid MedicoPutDTO m) {
		var medico = repository.findById(id).orElseThrow();
		medico.setNome(m.nome());
		medico.setTelefone(m.telefone());
		medico.setEndereco(m.endereço());
		repository.save(medico);
		return new MedicoDTO(medico);
	}

	public MedicoDTO deletarMedico(Long id) {
		var medico = repository.findById(id).orElseThrow();
		medico.setAtivo(false);
		repository.save(medico);
		return new MedicoDTO(medico);
	}
	
	
	
}
