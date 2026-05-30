package com.br.academiaApp.app_academia.exerciciosEscolhidos.infra.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.academiaApp.app_academia.exerciciosEscolhidos.infra.persistence.entity.EscolhidosEntity;

public interface RepositorioEscolhidos extends JpaRepository<EscolhidosEntity, Long> {

}
