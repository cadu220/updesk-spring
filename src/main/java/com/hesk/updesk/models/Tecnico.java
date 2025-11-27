package com.hesk.updesk.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Entity
@Data
public class Tecnico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario")
    private User usuario;

    @OneToMany(mappedBy = "tecnicoResponsavel")
    @ToString.Exclude
    private List<Ticket> chamados;

}
