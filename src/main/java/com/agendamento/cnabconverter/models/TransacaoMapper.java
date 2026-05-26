package com.agendamento.cnabconverter.models;

import com.agendamento.cnabconverter.dtos.TransacaoResponse;

public class TransacaoMapper {


    public static TransacaoResponse toResponse(Transacao transacao) {


        if (transacao == null) {
            return null;
        }

        return new TransacaoResponse(
                transacao.getId(),
                transacao.getTipo(),
                transacao.getData(),
                transacao.getCpf(),
                transacao.getHora(),
                transacao.getNomeDono(),
                transacao.getNomeLoja()
        );
    }
}