package com.projetoconfeitaria.demo.repository;

import com.projetoconfeitaria.demo.entity.Ingrediente;
import com.projetoconfeitaria.demo.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IngredienteRepository extends JpaRepository<Ingrediente, Integer> {
    @Query("SELECT i FROM Ingrediente i WHERE i.status >= 0")
    List<Ingrediente> listarIngredientesAtivos();

}
