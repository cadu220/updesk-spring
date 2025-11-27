package com.hesk.updesk.controller;

import com.hesk.updesk.dtos.ModeloChamadoRequestDTO;
import com.hesk.updesk.dtos.ModeloChamadoResponseDTO;
import com.hesk.updesk.service.ModeloChamadoService;
import jakarta.validation.Valid;
import jdk.jfr.Description;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/modelo")
public class ModeloChamadoController {

    @Autowired
    private ModeloChamadoService modeloChamadoService;

    @PostMapping
    @Description("")
    private ResponseEntity<ModeloChamadoResponseDTO> createModelo(@RequestBody @Valid ModeloChamadoRequestDTO dto){
        ModeloChamadoResponseDTO retorno = modeloChamadoService.createModelo(dto);
        return ResponseEntity.ok(retorno);
    }

}
