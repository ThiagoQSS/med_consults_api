package com.consultsapi.pweb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.consultsapi.pweb.entities.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Long>{
	
}
