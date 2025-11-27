package com.hesk.updesk.dtos;


import com.hesk.updesk.enums.CategoriaModelo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ModeloChamadoResponseDTO {

    private Long id;
    private String nome;
    private String descricao;
    private CategoriaModelo categoria;
}
