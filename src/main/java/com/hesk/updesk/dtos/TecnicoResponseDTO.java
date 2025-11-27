package com.hesk.updesk.dtos;

import com.hesk.updesk.models.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TecnicoResponseDTO {

    private Long id;
    private User usuario;
}
