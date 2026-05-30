package com.br.academiaApp.app_academia.treino.adapters.mappers;

import com.br.academiaApp.app_academia.treino.domain.TreinoDomain;
import com.br.academiaApp.app_academia.treino.infra.persistence.entity.TreinoEntity;

public class EntityMapperDomainTreino {

	public TreinoEntity converteDominioParaEntidade(TreinoDomain domain) {
		return new TreinoEntity(domain.getTipoTreino()); 
	}
	
	public TreinoDomain converteEntidadeParaDominio(TreinoEntity entidade) {
		return new TreinoDomain(entidade.getTipoTreino());
	}
	
	public TreinoDomain converteDtoParaDominio(CadastroTreinoDto dto) {
		return new TreinoDomain(dto.tipo());
	}
}