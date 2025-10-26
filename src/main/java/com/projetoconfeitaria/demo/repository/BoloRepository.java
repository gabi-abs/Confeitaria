package com.projetoconfeitaria.demo.repository;

import com.projetoconfeitaria.demo.entity.Bolo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BoloRepository extends JpaRepository<Bolo, Integer> {

    @Query("SELECT b FROM Bolo b WHERE b.status >= 0")
    List<Bolo> listarBolosAtivos();
}
