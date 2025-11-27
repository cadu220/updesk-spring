package com.hesk.updesk.models;

import com.hesk.updesk.enums.TipoResposta;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoResposta tipoResposta;

    private String valor;

    @ManyToOne
    @JoinColumn(name = "modelo")
    private ModeloChamado modelo;
}
