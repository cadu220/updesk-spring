package com.hesk.updesk.repository;

import com.hesk.updesk.models.Tecnico;
import com.hesk.updesk.models.User;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TecnicoRepositoryMapper {

    @Autowired
    private TecnicoRepository repository;

    @Named("findById")
    public Tecnico findById(Long id) {
        return id != null ? repository.findById(id).orElse(null) : null;
    }
}
