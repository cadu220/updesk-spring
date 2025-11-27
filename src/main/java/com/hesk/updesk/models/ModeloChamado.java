package com.hesk.updesk.models;

import com.hesk.updesk.enums.CategoriaModelo;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@Entity
public class ModeloChamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String descricao;

    @Enumerated(EnumType.STRING)
    private CategoriaModelo categoria;

    @OneToMany(mappedBy = "modelo")
    @ToString.Exclude
    private List<Tarefa> tarefa;
}
