package com.hesk.updesk.controller;

import com.hesk.updesk.dtos.TarefaRequestDTO;
import com.hesk.updesk.dtos.TarefaResponseDTO;
import com.hesk.updesk.service.TarefaService;
import jakarta.validation.Valid;
import jdk.jfr.Description;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    @Description("")
    private ResponseEntity<TarefaResponseDTO> createTarefa(@RequestBody @Valid TarefaRequestDTO dto){
        TarefaResponseDTO retorno = tarefaService.createTarefa(dto);
        return ResponseEntity.ok(retorno);
    }
}
