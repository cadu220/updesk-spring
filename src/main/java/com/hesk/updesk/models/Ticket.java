package com.hesk.updesk.models;

import com.hesk.updesk.enums.StatusTicket;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String descricao;

    private StatusTicket status;

    private LocalDateTime dataAbertura;

    private LocalDateTime dataFechamento;

    @ManyToOne
    @JoinColumn(name = "modeloChamado")
    @ToString.Exclude
    private ModeloChamado modeloChamado;

    @ManyToOne
    @JoinColumn(name = "tecnico")
    @ToString.Exclude
    private Tecnico tecnicoResponsavel;
}
