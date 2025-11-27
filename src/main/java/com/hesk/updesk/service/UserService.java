package com.hesk.updesk.service;

import com.hesk.updesk.dtos.UserRequestDTO;
import com.hesk.updesk.dtos.UserResponseDTO;
import com.hesk.updesk.models.User;
import com.hesk.updesk.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import utils.MapperUtil;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private MapperUtil mapperUtil;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByLogin(username);
    }

    public UserResponseDTO registerUser(UserRequestDTO data) {
        if (userRepository.findByLogin(data.getLogin()) != null) {
            throw new RuntimeException("Usuário já existe");
        }

        User user = mapperUtil.convertToEntity(data, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        this.userRepository.save(user);
        return mapperUtil.convertToDTO(user, UserResponseDTO.class);
    }
}
