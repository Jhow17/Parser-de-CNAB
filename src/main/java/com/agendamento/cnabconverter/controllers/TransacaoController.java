package com.agendamento.cnabconverter.controllers;


import com.agendamento.cnabconverter.dtos.TransacaoResponse;
import com.agendamento.cnabconverter.models.Transacao;
import com.agendamento.cnabconverter.services.TransacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;


@RestController
@RequestMapping("/cnab")
public class TransacaoController {
    @Autowired
    private TransacaoService transacaoService;

    @PostMapping("/uploadFile")
    public ResponseEntity<String> uploadFile(@RequestParam("file")MultipartFile file){
        transacaoService.processaCnab(file);
        return ResponseEntity.ok("Arquivo processado");

    }

    @GetMapping("/transacao")
    public List<TransacaoResponse> getAllTransactions(){
        return transacaoService.pegaTodas();
    }


}
