package com.hesk.updesk.repository;

import com.hesk.updesk.models.ModeloChamado;
import com.hesk.updesk.models.User;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ModeloRepositoryMapper {

    @Autowired
    private ModeloChamadoRepository repository;

    @Named("findById")
    public ModeloChamado findById(Long id) {
        return id != null ? repository.findById(id).orElse(null) : null;
    }
}
