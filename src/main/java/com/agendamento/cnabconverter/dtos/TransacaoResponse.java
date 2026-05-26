package com.agendamento.cnabconverter.dtos;

import com.agendamento.cnabconverter.models.TipoTransacao;

import java.time.LocalDate;
import java.time.LocalTime;

public record TransacaoResponse(
    Long id,

    TipoTransacao tipo,

    LocalDate data,
    String cpf,
    LocalTime hora,
    String nomeDono,
    String nomeLoja)
{}
