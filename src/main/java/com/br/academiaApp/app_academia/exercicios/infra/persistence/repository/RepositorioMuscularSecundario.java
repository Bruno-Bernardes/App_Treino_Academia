package com.br.academiaApp.app_academia.exercicios.infra.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.academiaApp.app_academia.exercicios.infra.persistence.entity.GrupoMuscularSecundarioEntity;

public interface RepositorioMuscularSecundario extends JpaRepository<GrupoMuscularSecundarioEntity, Long>{

}
