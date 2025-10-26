package com.projetoconfeitaria.demo.service;

import com.projetoconfeitaria.demo.config.SecurityConfiguration;
import com.projetoconfeitaria.demo.dto.LoginUserDto;
import com.projetoconfeitaria.demo.dto.RecoveryJwtTokenDto;
import com.projetoconfeitaria.demo.dto.request.UsuarioDTORequest;
import com.projetoconfeitaria.demo.dto.response.UsuarioDTOResponse;
import com.projetoconfeitaria.demo.entity.Role;
import com.projetoconfeitaria.demo.entity.Usuario;
import com.projetoconfeitaria.demo.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Autowired
    private SecurityConfiguration securityConfiguration;


    // / Método responsável por autenticar um usuário e retornar um token JWT
    public RecoveryJwtTokenDto autentificaUsuario(LoginUserDto loginUserDto) {
        // Cria um objeto de autenticação com o email e a senha do usuário
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                new UsernamePasswordAuthenticationToken(loginUserDto.login(), loginUserDto.senha());

        // Autentica o usuário com as credenciais fornecidas
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

        // Obtém o objeto UserDetails do usuário autenticado
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        // Gera um token JWT para o usuário autenticado
        return new RecoveryJwtTokenDto(jwtTokenService.generateToken(userDetails));
    }


    public void criarUsuario(UsuarioDTORequest usuarioDTORequest) {
        // Criação do Role, se necessário
        Role role = new Role();
        role.setName(usuarioDTORequest.getRole());

        // Criação do Usuario com todos os campos necessários
        Usuario usuario = new Usuario();

        usuario.setLogin(usuarioDTORequest.getLogin());
        usuario.setSenha(securityConfiguration.passwordEncoder().encode(usuarioDTORequest.getSenha()));
        usuario.setStatus(1);
        usuario.setRoles(List.of(role));


        // Salvando o usuário no banco de dados
        usuarioRepository.save(usuario);
    }

    public List<UsuarioDTOResponse> listarUsuarios() {
        List<Usuario> usuarios = usuarioRepository.listarUsuariosAtivos();
        return usuarios.stream()
                .map(usuario -> modelMapper.map(usuario, UsuarioDTOResponse.class))
                .collect(Collectors.toList());
    }


}
