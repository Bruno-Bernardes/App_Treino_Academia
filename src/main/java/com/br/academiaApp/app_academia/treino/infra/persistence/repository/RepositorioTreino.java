package com.br.academiaApp.app_academia.treino.infra.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.br.academiaApp.app_academia.treino.infra.persistence.entity.TreinoEntity;

public interface RepositorioTreino extends JpaRepository<TreinoEntity, Long>{
	
	
}
