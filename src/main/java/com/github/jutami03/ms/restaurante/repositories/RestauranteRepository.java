package com.github.jutami03.ms.restaurante.repositories;

import com.github.jutami03.ms.restaurante.entities.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {
}
