package com.br.academiaApp.app_academia.exerciciosEscolhidos.adapters.mappers;

import java.util.ArrayList;
import java.util.List;

import com.br.academiaApp.app_academia.exerciciosEscolhidos.domain.EscolhidosDomain;
import com.br.academiaApp.app_academia.exerciciosEscolhidos.infra.persistence.entity.EscolhidosEntity;

public class EntityMapperDomainEscolhidos {

	public EscolhidosDomain converteEntidadeParaDomain(EscolhidosEntity entidade) {
		return new EscolhidosDomain(entidade.getSeries(), entidade.getRepeticoes(), entidade.getId_exercicio(), entidade.getId_treino());
	}
	
	public EscolhidosEntity converteDomainParaEntidade(EscolhidosDomain domain) {
		return new EscolhidosEntity(domain.getSeries(), domain.getRepeticoes(), domain.getExercicio_concluido(), domain.getId_exercicio(), domain.getId_treino());
	}
	
	public List<EscolhidosDomain> converteDtoParaDominio(List<CadastraEscolhidosDto> dto, Long id_treino) {
		List<EscolhidosDomain> lista = new ArrayList<>();
		
		for(CadastraEscolhidosDto novo: dto) {
			lista.add(new EscolhidosDomain(novo.series(), novo.repeticoes(), novo.id_exercicio(), id_treino));
		}
		
		return lista;
	}
}