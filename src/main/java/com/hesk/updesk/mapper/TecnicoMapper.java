package com.hesk.updesk.mapper;

import com.hesk.updesk.dtos.TecnicoRequestDTO;
import com.hesk.updesk.dtos.TecnicoResponseDTO;
import com.hesk.updesk.models.Tecnico;
import com.hesk.updesk.repository.UserRepositoryMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = "spring",  nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        uses = {UserRepositoryMapper.class} )
public interface TecnicoMapper {

    @Mapping(target = "usuario", source = "usuario", qualifiedByName = "findById")
    Tecnico toEntity(TecnicoRequestDTO dto);

    @Mapping(target = "usuario", source = "usuario" )
    TecnicoResponseDTO toDto(Tecnico entity);
}
