package com.hesk.updesk.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponseDTO {

    private Long id;
    private String titulo;
    private String descricao;
    private TecnicoResponseDTO tecnicoResponsavel;
    private ModeloChamadoResponseDTO modeloChamado;

}
