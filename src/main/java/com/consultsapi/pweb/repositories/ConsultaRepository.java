package com.consultsapi.pweb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.consultsapi.pweb.entities.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

}
