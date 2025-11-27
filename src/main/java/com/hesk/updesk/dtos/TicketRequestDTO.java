package com.hesk.updesk.dtos;

import com.hesk.updesk.enums.StatusTicket;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketRequestDTO {

    private String titulo;
    private String descricao;
    private StatusTicket status;
    private Long tecnicoResponsavel;
    private Long modeloChamado;
}
