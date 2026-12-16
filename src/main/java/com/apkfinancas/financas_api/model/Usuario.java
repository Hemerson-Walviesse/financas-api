package com.apkfinancas.financas_api.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "usuarios")
@Getter @Setter @NoArgsConstructor
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    /** Nulo para quem entrou só com o Google. */
    private String senhaHash;

    @Column(unique = true)
    private String googleId;

    @CreationTimestamp
    private Instant criadoEm;

    /**
     * Saldo real da conta no fim do dia {@link #dataSaldoInicial}. É o ponto de partida para
     * calcular o saldo de cada mês, já que os lançamentos começam no meio da história da conta.
     */
    @Column(precision = 12, scale = 2)
    private BigDecimal saldoInicial;

    private LocalDate dataSaldoInicial;
}
