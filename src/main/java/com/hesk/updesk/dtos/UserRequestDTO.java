package com.hesk.updesk.dtos;

import com.hesk.updesk.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {

    private String name;
    private String login;
    private String password;
    private UserRole role;
}
