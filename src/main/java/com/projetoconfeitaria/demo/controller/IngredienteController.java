package com.projetoconfeitaria.demo.controller;

import com.projetoconfeitaria.demo.dto.response.IngredienteDTOResponse;
import com.projetoconfeitaria.demo.dto.response.UsuarioDTOResponse;
import com.projetoconfeitaria.demo.service.IngredienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ingrediente")
@Tag(name="Ingrediente", description = "Api de gerenciamento de ingredientes")
public class IngredienteController {

    private IngredienteService ingredienteService;

    public IngredienteController(IngredienteService ingredienteService) {
        this.ingredienteService = ingredienteService;
    }

    @GetMapping("/listar")
    @Operation(summary="Listar ingrediente", description="Endpoint para listar todos os ingredientes")
    public ResponseEntity<List<IngredienteDTOResponse>> listarIngredientes() {
        return ResponseEntity.ok(ingredienteService.listarIngredientes());
    }


}
