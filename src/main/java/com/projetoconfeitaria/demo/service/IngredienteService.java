package com.projetoconfeitaria.demo.service;

import com.projetoconfeitaria.demo.dto.response.IngredienteDTOResponse;
import com.projetoconfeitaria.demo.dto.response.UsuarioDTOResponse;
import com.projetoconfeitaria.demo.entity.Ingrediente;
import com.projetoconfeitaria.demo.entity.Usuario;
import com.projetoconfeitaria.demo.repository.IngredienteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class IngredienteService {

    @Autowired
    private IngredienteRepository ingredienteRepository;

    @Autowired
    private ModelMapper modelMapper;


    public List<IngredienteDTOResponse> listarIngredientes() {
        List<Ingrediente> ingredientes = ingredienteRepository.listarIngredientesAtivos();
        return ingredientes.stream()
                .map(ingrediente -> modelMapper.map(ingrediente, IngredienteDTOResponse.class))
                .collect(Collectors.toList());
    }
}
