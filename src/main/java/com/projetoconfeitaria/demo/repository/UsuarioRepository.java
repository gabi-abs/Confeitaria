package com.projetoconfeitaria.demo.repository;

import com.projetoconfeitaria.demo.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    @Query("SELECT u FROM Usuario u WHERE u.status >= 0")
    List<Usuario> listarUsuariosAtivos();

    Optional<Usuario> findByLogin(String login);

}
