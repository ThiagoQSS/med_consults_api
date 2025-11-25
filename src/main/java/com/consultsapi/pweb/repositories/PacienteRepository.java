package com.consultsapi.pweb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.consultsapi.pweb.entities.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
	
}
