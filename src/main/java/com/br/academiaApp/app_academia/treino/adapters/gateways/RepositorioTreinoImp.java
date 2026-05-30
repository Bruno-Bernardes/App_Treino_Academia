package com.br.academiaApp.app_academia.treino.adapters.gateways;

import com.br.academiaApp.app_academia.treino.adapters.mappers.EntityMapperDomainTreino;
import com.br.academiaApp.app_academia.treino.aplication.ports.output.TreinoRepositorio;
import com.br.academiaApp.app_academia.treino.domain.TreinoDomain;
import com.br.academiaApp.app_academia.treino.infra.persistence.entity.TreinoEntity;
import com.br.academiaApp.app_academia.treino.infra.persistence.repository.RepositorioTreino;

public class RepositorioTreinoImp implements TreinoRepositorio{
	private RepositorioTreino repo;
	private EntityMapperDomainTreino mapper;
	
	public RepositorioTreinoImp(RepositorioTreino repo, EntityMapperDomainTreino mapper) {
		this.repo = repo;
		this.mapper = mapper;
	}
	
	@Override
	public Long save(TreinoDomain domain) {
		TreinoEntity entidade =  this.mapper.converteDominioParaEntidade(domain);
		
		entidade = this.repo.save(entidade);
		
		return entidade.getId();
	}
	
}
