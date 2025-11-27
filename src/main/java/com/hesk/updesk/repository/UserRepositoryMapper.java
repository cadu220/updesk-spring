package com.hesk.updesk.repository;

import com.hesk.updesk.models.User;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserRepositoryMapper {

    @Autowired
    private UserRepository userRepository;

    @Named("findById")
    public User findById(Long id) {
        return id != null ? userRepository.findById(id).orElse(null) : null;
    }
}
