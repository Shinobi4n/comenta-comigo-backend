
package com.comentacomigo.comenta_comigo_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.comentacomigo.comenta_comigo_backend.model.Genero;

public interface GeneroRepository extends JpaRepository<Genero, Long> {

    boolean existsByNome(String nome);
}
