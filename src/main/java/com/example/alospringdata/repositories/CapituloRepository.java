package com.example.alospringdata.repositories;

import com.example.alospringdata.entities.Capitulo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CapituloRepository extends JpaRepository<Capitulo, Long> {
}
