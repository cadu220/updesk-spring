package com.hesk.updesk.dtos;

import com.hesk.updesk.enums.TipoResposta;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TarefaRequestDTO {
    private Long id;

    private TipoResposta tipoResposta;

    private String valor;

    private Long modelo;

}
