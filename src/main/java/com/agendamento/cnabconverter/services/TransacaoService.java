package com.agendamento.cnabconverter.services;

import com.agendamento.cnabconverter.dtos.TransacaoResponse;
import com.agendamento.cnabconverter.models.TipoTransacao;
import com.agendamento.cnabconverter.models.Transacao;
import com.agendamento.cnabconverter.models.TransacaoMapper;
import com.agendamento.cnabconverter.repositories.TransacaoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransacaoService {

    @Autowired
    private TransacaoRepository transacaoRepository;


    public void processaCnab(MultipartFile multiPartiFile){
        try (BufferedReader br = new BufferedReader(new InputStreamReader(multiPartiFile.getInputStream()))){
            String linha;
            while((linha = br.readLine()) != null){

                Transacao transacao = parserLine(linha);
                transacaoRepository.save(transacao);

            }


        }catch(IOException ex){
            ex.printStackTrace();
        }
    }

    public Transacao parserLine(String line){
        TipoTransacao tipo = TipoTransacao.pegaTransacao(Integer.parseInt(line.substring(0,1)));
       try {
           Transacao newtransacao = Transacao.builder()
                   .tipo(tipo.getCodi())
                   .descricao(tipo.getDescricao())
                   .natureza(tipo.getNatureza())
                   .data(LocalDate.parse(line.substring(1, 9), DateTimeFormatter.BASIC_ISO_DATE))
                   .valor(Double.parseDouble(line.substring(9, 19)) / 100)
                   .cpf(line.substring(19, 30))
                   .cartao(line.substring(30, 42))
                   .hora(LocalTime.parse(line.substring(42, 48) , DateTimeFormatter.ofPattern("HHmmss")))
                   .nomeDono(line.substring(48, 62).trim())
                   .nomeLoja(line.substring(62,line.length()))
                   .build();
           return newtransacao;
       }catch (NumberFormatException excpt){
           System.out.println("Erro ao converter o documento");
           System.out.println(excpt);
       }
       return null;

    }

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
