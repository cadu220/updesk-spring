package com.hesk.updesk.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor // <-- necessário para o ModelMapper funcionar corretamente
public class UserResponseDTO {

    private String name;
    private String login;
    private String password;
    private String role;
}
