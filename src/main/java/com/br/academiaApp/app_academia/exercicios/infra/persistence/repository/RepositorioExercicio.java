package com.br.academiaApp.app_academia.exercicios.infra.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.academiaApp.app_academia.exercicios.infra.persistence.entity.ExercicioEntity;

public interface RepositorioExercicio extends JpaRepository<ExercicioEntity, Long>{

}