package com.hesk.updesk.service;

import com.hesk.updesk.dtos.TarefaRequestDTO;
import com.hesk.updesk.dtos.TarefaResponseDTO;
import com.hesk.updesk.mapper.TarefaMapper;
import com.hesk.updesk.models.Tarefa;
import com.hesk.updesk.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utils.MapperUtil;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private TarefaMapper mapperUtil;

    public TarefaResponseDTO createTarefa(TarefaRequestDTO dto){
        Tarefa tarefa = mapperUtil.toEntity(dto);
        Tarefa newTarefa = tarefaRepository.save(tarefa);
        return mapperUtil.toDto(newTarefa);
    }
}
