package com.br.academiaApp.app_academia.exerciciosEscolhidos.adapters.gateways;

import com.br.academiaApp.app_academia.exerciciosEscolhidos.adapters.mappers.EntityMapperDomainEscolhidos;
import com.br.academiaApp.app_academia.exerciciosEscolhidos.aplication.ports.output.EscolhidosRepositorio;
import com.br.academiaApp.app_academia.exerciciosEscolhidos.domain.EscolhidosDomain;
import com.br.academiaApp.app_academia.exerciciosEscolhidos.infra.persistence.entity.EscolhidosEntity;
import com.br.academiaApp.app_academia.exerciciosEscolhidos.infra.persistence.repository.RepositorioEscolhidos;

public class RepositorioEscolhidosImp implements EscolhidosRepositorio{
	private RepositorioEscolhidos repo;
	private EntityMapperDomainEscolhidos mapper;
	
	public RepositorioEscolhidosImp(RepositorioEscolhidos repo, EntityMapperDomainEscolhidos mapper) {
		this.repo = repo;
		this.mapper = mapper;
	}
	
	@Override
	public void save(EscolhidosDomain domain) {
		EscolhidosEntity entidade = this.mapper.converteDomainParaEntidade(domain);
		
		this.repo.save(entidade);
	}

}
