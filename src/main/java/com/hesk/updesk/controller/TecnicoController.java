package com.hesk.updesk.controller;

import com.hesk.updesk.dtos.TecnicoRequestDTO;
import com.hesk.updesk.dtos.TecnicoResponseDTO;
import com.hesk.updesk.service.TecnicoService;
import jakarta.validation.Valid;
import jdk.jfr.Description;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tecnico")
public class TecnicoController {

    @Autowired
    private TecnicoService tecnicoService;

    @PostMapping
    @Description("cria tecnico")
    private ResponseEntity<TecnicoResponseDTO> insertTecnico(@RequestBody @Valid TecnicoRequestDTO dto){
        TecnicoResponseDTO retorno = tecnicoService.createTecnico(dto);
        return ResponseEntity.ok(retorno);
    }

    @PutMapping("/{id}")
    @Description("Atualiza tecnico")
    private ResponseEntity<TecnicoResponseDTO> insertTecnico(@PathVariable Long id, @RequestBody @Valid TecnicoRequestDTO dto){
        TecnicoResponseDTO retorno = tecnicoService.updateTecnico(id, dto);
        return ResponseEntity.ok(retorno);
    }
}
