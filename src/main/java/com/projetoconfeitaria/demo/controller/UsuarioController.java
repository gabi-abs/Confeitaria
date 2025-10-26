package com.projetoconfeitaria.demo.controller;

import com.projetoconfeitaria.demo.dto.LoginUserDto;
import com.projetoconfeitaria.demo.dto.RecoveryJwtTokenDto;
import com.projetoconfeitaria.demo.dto.request.UsuarioDTORequest;
import com.projetoconfeitaria.demo.dto.response.UsuarioDTOResponse;
import com.projetoconfeitaria.demo.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuario")
@Tag(name="Usuario", description = "Api de gerenciamento de usuarios")
public class UsuarioController {

    private UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<RecoveryJwtTokenDto> authenticateUser(@RequestBody LoginUserDto loginUserDto) {
        RecoveryJwtTokenDto token = usuarioService.autentificaUsuario(loginUserDto);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

    @PostMapping("/criar")
    @Operation(summary="Criar usuarios", description="Endpoint para cadastrar um novo usuarios")
    public ResponseEntity<Void> criarUsuario(@Valid @RequestBody UsuarioDTORequest usuario){
        usuarioService.criarUsuario(usuario);
        return new ResponseEntity <> (HttpStatus.CREATED);

    }

    @GetMapping("/listar")
    @Operation(summary="Listar usuario", description="Endpoint para listar todos os usuarios")
    public ResponseEntity<List<UsuarioDTOResponse>> listarUsuarios() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }
}
