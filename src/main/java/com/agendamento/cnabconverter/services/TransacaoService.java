package com.agendamento.cnabconverter.services;

import com.agendamento.cnabconverter.dtos.TransacaoResponse;
import com.agendamento.cnabconverter.models.Transacao;
import com.agendamento.cnabconverter.models.TransacaoMapper;
import com.agendamento.cnabconverter.repositories.TransacaoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransacaoService {

    @Autowired
    private TransacaoRepository transacaoRepository;


//    public TransacaoResponse processaCnab(){
//        System.out.println("Cotas");
//    }

    public List<TransacaoResponse> pegaTodas(){
        return transacaoRepository.findAll()
                .stream()
                .map(TransacaoMapper::toResponse)
                .toList();
    }

    public TransacaoResponse pegaById(Long id){
        Transacao transacaoEncontrada = transacaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transacao nao encontrado"));

        return TransacaoMapper.toResponse(transacaoEncontrada);
    }

    public void deletar(Long id) {
        if (!transacaoRepository.existsById(id)) {
            throw new EntityNotFoundException("Transacao não encontrado com o ID: " + id);
        }
        transacaoRepository.deleteById(id);
    }




}
