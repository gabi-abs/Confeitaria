package com.projetoconfeitaria.demo.controller;

import com.projetoconfeitaria.demo.dto.request.BoloDTORequest;
import com.projetoconfeitaria.demo.dto.response.BoloDTOResponse;
import com.projetoconfeitaria.demo.service.BoloService;
import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bolo")
@Tag(name="Bolo", description = "Api de gerenciamento de bolos")
public class BoloController {

    private BoloService boloService;

    public BoloController(BoloService boloService) {
        this.boloService = boloService;
    }


    @PostMapping("/criar")
    @Operation(summary="Criar bolos", description="Endpoint para cadastrar um novo bolo")
    public ResponseEntity<Void> criarBolo(@Valid @RequestBody BoloDTORequest bolo){
        boloService.criarBolo(bolo);
        return new ResponseEntity <> (HttpStatus.CREATED);
    }

    @GetMapping("/listar")
    @Operation(summary="Listar bolo", description="Endpoint para listar todos os bolos")
    public ResponseEntity<List<BoloDTOResponse>> listarBolos() {
        return ResponseEntity.ok(boloService.listarBolos());
    }
}
