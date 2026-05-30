package com.br.academiaApp.app_academia.exercicios.adapters.gateways;

import com.br.academiaApp.app_academia.exercicios.adapters.mappers.EntityMapperDomainExercicio;
import com.br.academiaApp.app_academia.exercicios.aplication.ports.output.ExercicioRepository;
import com.br.academiaApp.app_academia.exercicios.domain.ExerciciosDomain;
import com.br.academiaApp.app_academia.exercicios.domain.Grupo_muscular_principal;
import com.br.academiaApp.app_academia.exercicios.domain.Grupo_muscular_secundario;
import com.br.academiaApp.app_academia.exercicios.infra.persistence.entity.ExercicioEntity;
import com.br.academiaApp.app_academia.exercicios.infra.persistence.entity.GrupoMuscularPrincipalEntity;
import com.br.academiaApp.app_academia.exercicios.infra.persistence.entity.GrupoMuscularSecundarioEntity;
import com.br.academiaApp.app_academia.exercicios.infra.persistence.repository.RepositorioExercicio;
import com.br.academiaApp.app_academia.exercicios.infra.persistence.repository.RepositorioMuscularPrincipal;
import com.br.academiaApp.app_academia.exercicios.infra.persistence.repository.RepositorioMuscularSecundario;

public class RepositorioExercicioImp implements ExercicioRepository{
	private RepositorioExercicio repExer;
	private RepositorioMuscularPrincipal repPrinc;
	private RepositorioMuscularSecundario repSecund;
	private EntityMapperDomainExercicio mapper;
	
	
	public RepositorioExercicioImp(RepositorioExercicio repExer, RepositorioMuscularPrincipal repPrinc,
			RepositorioMuscularSecundario repSecund, EntityMapperDomainExercicio mapper) {
		this.repExer = repExer;
		this.repPrinc = repPrinc;
		this.repSecund = repSecund;
		this.mapper = mapper;
	}

	@Override
	public Long save(ExerciciosDomain exercicio) {
		ExercicioEntity entidade = this.mapper.converteDominioParaEntidade(exercicio);
		
		entidade = this.repExer.save(entidade);
		
		return entidade.getId();
	}

	@Override
	public void save(Grupo_muscular_principal princ) {
		GrupoMuscularPrincipalEntity troca  =  this.mapper.converteDominioParaEntidade(princ);
		
		this.repPrinc.save(troca);
		
	}

	@Override
	public void save(Grupo_muscular_secundario sec) {
		GrupoMuscularSecundarioEntity troca = this.mapper.converteDominioParaEntidade(sec);
		
		this.repSecund.save(troca);
		
	}
	
}