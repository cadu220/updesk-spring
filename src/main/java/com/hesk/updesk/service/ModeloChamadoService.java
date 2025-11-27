package com.hesk.updesk.service;

import com.hesk.updesk.dtos.ModeloChamadoRequestDTO;
import com.hesk.updesk.dtos.ModeloChamadoResponseDTO;
import com.hesk.updesk.models.ModeloChamado;
import com.hesk.updesk.repository.ModeloChamadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utils.MapperUtil;

@Service
public class ModeloChamadoService {

    @Autowired
    private ModeloChamadoRepository modeloChamadoRepository;

    @Autowired
    private MapperUtil mapperUtil;

    public ModeloChamadoResponseDTO createModelo(ModeloChamadoRequestDTO dto){
        ModeloChamado modelo = mapperUtil.convertToEntity(dto, ModeloChamado.class);
        ModeloChamado newModelo = modeloChamadoRepository.save(modelo);
        return mapperUtil.convertToDTO(newModelo, ModeloChamadoResponseDTO.class);
    }
}
