package com.agendamento.cnabconverter.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class Transacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(nullable = false, name = "codigo_transacao")
    private Integer tipo;

    @Column(nullable = false, name = "descricao_transacao")
    private String descricao;

    @Column(nullable = false, name = "natureza_transacao")
    private String natureza;


    @Column(nullable = false, name = "data_transacao")
    private LocalDate data;

    @Column(nullable = false, name = "valor_transacao")
    private Double valor;

    @Column(nullable = false,length = 11)
    private String cpf ;

    @Column(nullable = false, name = "numero_cartao", length = 12)
    private String cartao;

    @Column(nullable = false, name = "hora_transacao")
    private LocalTime hora;

    @Column(nullable = false, name = "nome_dono")
    private String nomeDono;

    @Column(nullable = false, name = "nome_loja")
    private String nomeLoja;
}
