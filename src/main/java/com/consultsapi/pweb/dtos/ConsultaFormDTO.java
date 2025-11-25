package com.consultsapi.pweb.dtos;

import java.time.LocalDateTime;

public record ConsultaFormDTO(Long pacienteId, Long medicoId, LocalDateTime data) {

}
