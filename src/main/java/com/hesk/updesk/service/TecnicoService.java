package com.hesk.updesk.service;

import com.hesk.updesk.dtos.TecnicoRequestDTO;
import com.hesk.updesk.dtos.TecnicoResponseDTO;
import com.hesk.updesk.mapper.TecnicoMapper;
import com.hesk.updesk.models.Tecnico;
import com.hesk.updesk.repository.TecnicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utils.MapperUtil;

@Service
public class TecnicoService {


    @Autowired
    private TecnicoRepository tecnicoRepository;
    @Autowired
    private TecnicoMapper mapperUtil;

    public TecnicoResponseDTO createTecnico(TecnicoRequestDTO dto){
        Tecnico tecnico = mapperUtil.toEntity(dto);
        Tecnico newTecnico = tecnicoRepository.save(tecnico);
        return mapperUtil.toDto(newTecnico);
    }

    public TecnicoResponseDTO updateTecnico(Long id, TecnicoRequestDTO dto){
        Tecnico existing = tecnicoRepository.findById(id).orElseThrow(() -> new RuntimeException("tecnico não encontrado"));
        Tecnico tecnico  = tecnicoRepository.save(mapperUtil.toEntity(dto));
        return mapperUtil.toDto(tecnico);
    }

}
