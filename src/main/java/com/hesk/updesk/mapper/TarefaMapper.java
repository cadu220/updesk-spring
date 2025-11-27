package com.hesk.updesk.mapper;

import com.hesk.updesk.dtos.TarefaRequestDTO;
import com.hesk.updesk.dtos.TarefaResponseDTO;
import com.hesk.updesk.dtos.TecnicoRequestDTO;
import com.hesk.updesk.models.Tarefa;
import com.hesk.updesk.models.Tecnico;
import com.hesk.updesk.repository.ModeloRepositoryMapper;
import com.hesk.updesk.repository.UserRepositoryMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = "spring",  nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        uses = {ModeloRepositoryMapper.class})
public interface TarefaMapper {

        @Mapping(target = "modelo", source = "modelo", qualifiedByName = "findById")
        Tarefa toEntity(TarefaRequestDTO dto);

        TarefaResponseDTO toDto(Tarefa entity);
}
