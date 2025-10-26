package com.projetoconfeitaria.demo.service;

import com.projetoconfeitaria.demo.dto.request.BoloDTORequest;

import com.projetoconfeitaria.demo.dto.response.BoloDTOResponse;
import com.projetoconfeitaria.demo.entity.Bolo;

import com.projetoconfeitaria.demo.repository.BoloRepository;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BoloService {

    @Autowired
    private BoloRepository boloRepository;

    @Autowired
    private ModelMapper modelMapper;


    public void criarBolo(BoloDTORequest boloDTORequest) {

        Bolo bolo = new Bolo();

        bolo.setDescricao(boloDTORequest.getDescricao());
        bolo.setNome(boloDTORequest.getNome());
        bolo.setStatus(1);

        boloRepository.save(bolo);
    }

    public List<BoloDTOResponse> listarBolos() {
        List<Bolo> bolos = boloRepository.listarBolosAtivos();
        return bolos.stream()
                .map(bolo -> modelMapper.map(bolo, BoloDTOResponse.class))
                .collect(Collectors.toList());
    }

}
