package com.github.jutami03.ms.restaurante.service;

import com.github.jutami03.ms.restaurante.dto.RestauranteDTO;
import com.github.jutami03.ms.restaurante.entities.Restaurante;
import com.github.jutami03.ms.restaurante.exceptions.ResourceNotFoundException;
import com.github.jutami03.ms.restaurante.repositories.RestauranteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestauranteService {
    @Autowired
    private RestauranteRepository restauranteRepository;

    @Transactional(readOnly = true)
    public List<RestauranteDTO>findAllRestaurantes(){
        List<Restaurante>restaurantes = restauranteRepository.findAll();

        return restaurantes.stream().map(RestauranteDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public RestauranteDTO findRestauranteById(Long id){
        Restaurante restaurante = restauranteRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Recurso não encontrado. ID: " + id)
        );
        return new RestauranteDTO(restaurante);
    }

    @Transactional
    public RestauranteDTO saveRestaurante(RestauranteDTO restauranteDTO){
        Restaurante restaurante = new Restaurante();
        copyDtoToRestaurante(restauranteDTO, restaurante);
        restaurante = restauranteRepository.save(restaurante);
        return new RestauranteDTO(restaurante);
    }

    private void copyDtoToRestaurante(RestauranteDTO restauranteDTO, Restaurante restaurante){
        restaurante.setNome(restauranteDTO.getNome());
        restaurante.setEndereco(restauranteDTO.getEndereco());
        restaurante.setCidade(restauranteDTO.getCidade());
        restaurante.setUf(restauranteDTO.getUf());
    }

    @Transactional
    public RestauranteDTO updateRestaurante(Long id, RestauranteDTO restauranteDTO){
        try {
            Restaurante restaurante = restauranteRepository.getReferenceById(id);
            copyDtoToRestaurante(restauranteDTO, restaurante);
            restaurante = restauranteRepository.save(restaurante);
            return new RestauranteDTO(restaurante);
        }catch (EntityNotFoundException e){
            throw new ResourceNotFoundException("Recurso não encontrado. ID: " + id);
        }
    }

    @Transactional
    public void deleteRestauranteById(Long id){
        if(!restauranteRepository.existsById(id)){
            throw new ResourceNotFoundException("Recurso não encontrado. ID: " + id);
        }

        restauranteRepository.deleteById(id);
    }
}


