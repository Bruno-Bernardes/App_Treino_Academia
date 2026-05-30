package com.br.academiaApp.app_academia.exercicios.adapters.mappers;

import java.util.ArrayList;
import java.util.List;
import com.br.academiaApp.app_academia.exercicios.domain.ExerciciosDomain;
import com.br.academiaApp.app_academia.exercicios.domain.Grupo_muscular_principal;
import com.br.academiaApp.app_academia.exercicios.domain.Grupo_muscular_secundario;
import com.br.academiaApp.app_academia.exercicios.infra.persistence.entity.ExercicioEntity;
import com.br.academiaApp.app_academia.exercicios.infra.persistence.entity.GrupoMuscularPrincipalEntity;
import com.br.academiaApp.app_academia.exercicios.infra.persistence.entity.GrupoMuscularSecundarioEntity;

public class EntityMapperDomainExercicio {

	//exercicio
	public ExercicioEntity converteDominioParaEntidade(ExerciciosDomain domain) {
		return new ExercicioEntity(domain.getNome(), domain.getDescricao(), domain.getUrl_video(), domain.getNivel_dificuldade(), 
				domain.getSeries(), domain.getRepeticoes(),domain.getTempo_descanso(), domain.getNumero_do_equipamento());				
	}

	public ExerciciosDomain converteEntidadeParaDominio(ExercicioEntity entity) {
		return new ExerciciosDomain(entity.getNome(), entity.getDescricao(), entity.getUrl_video(), entity.getNivel_dificuldade(), 
				entity.getSeries(), entity.getRepeticoes(),entity.getTempo_descanso(), entity.getNumero_do_equipamento());
	}
	//DTOS Exercicios
	public ExerciciosDomain converteDtoParaDominio(CadastraExercicioDto dto) {
		List<Grupo_muscular_principal> principal = new ArrayList<>();
		List<Grupo_muscular_secundario> secundario = new ArrayList<>();
		
		for(MuscularPrincipalDto dtoPrin: dto.principal()) {
			principal.add(new Grupo_muscular_principal(dtoPrin.nome()));
		}
		for(MuscularSecundarioDto dtoSec: dto.secundario()) {
			secundario.add(new Grupo_muscular_secundario(dtoSec.nome()));
		}
		
		return new ExerciciosDomain(dto.nome(), dto.descricao(), dto.url_video(), dto.nivel_dificuldade(), dto.series(), dto.repeticoes(),
				dto.tempo_descanso(), dto.numero_do_equipamento(), principal, secundario);
	}
	
	public CadastraExercicioDto converteDominioParaDto(ExerciciosDomain domain) {
		List<MuscularPrincipalDto> dtoPrincipal = new ArrayList<>();
		List<MuscularSecundarioDto> dtoSecundario = new ArrayList<>();
		
		for(Grupo_muscular_principal p: domain.getPrincipal()) {
			dtoPrincipal.add(new MuscularPrincipalDto(p.getNome_musculo_principal()));
		}
		
		for(Grupo_muscular_secundario s: domain.getSecundario()) {
			dtoSecundario.add(new MuscularSecundarioDto(s.getGrupo_muscular_secundario()));
		}
		
		return new CadastraExercicioDto(domain.getNome(), domain.getDescricao(), domain.getUrl_video(), domain.getNivel_dificuldade(),
				domain.getSeries(), domain.getRepeticoes(), domain.getTempo_descanso(), domain.getNumero_do_equipamento(), dtoPrincipal, dtoSecundario);
	}
	
	//grupo muscular principal
	public GrupoMuscularPrincipalEntity converteDominioParaEntidade(Grupo_muscular_principal domain) {
		return new GrupoMuscularPrincipalEntity(domain.getNome_musculo_principal(), domain.getId_exercicio());
	}
		
	//grupo muscular secundario
	public GrupoMuscularSecundarioEntity converteDominioParaEntidade(Grupo_muscular_secundario domain) {
		return new GrupoMuscularSecundarioEntity(domain.getGrupo_muscular_secundario(), domain.getId_exercicio());
	}
		
}