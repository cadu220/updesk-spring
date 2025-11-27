package com.hesk.updesk.mapper;

import com.hesk.updesk.dtos.TicketRequestDTO;
import com.hesk.updesk.dtos.TicketResponseDTO;
import com.hesk.updesk.models.Ticket;
import com.hesk.updesk.repository.ModeloChamadoRepository;
import com.hesk.updesk.repository.ModeloRepositoryMapper;
import com.hesk.updesk.repository.TecnicoRepositoryMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = "spring",  nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        uses = {TecnicoRepositoryMapper.class, ModeloRepositoryMapper.class} )
public interface TicketMapper {

    @Mapping(target="tecnicoResponsavel", source="tecnicoResponsavel", qualifiedByName = "findById")
    @Mapping(target ="modeloChamado", source="modeloChamado", qualifiedByName = "findById")
    Ticket toEntity(TicketRequestDTO dto);

    TicketResponseDTO toDto(Ticket entity);
}
