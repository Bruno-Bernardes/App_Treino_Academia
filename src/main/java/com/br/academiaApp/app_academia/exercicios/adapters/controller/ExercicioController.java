package com.br.academiaApp.app_academia.exercicios.adapters.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.br.academiaApp.app_academia.exercicios.adapters.mappers.CadastraExercicioDto;
import com.br.academiaApp.app_academia.exercicios.adapters.mappers.EntityMapperDomainExercicio;
import com.br.academiaApp.app_academia.exercicios.aplication.ports.input.IComandosExercicio;
import com.br.academiaApp.app_academia.exercicios.domain.ExerciciosDomain;

@Controller
@RequestMapping("/exercicio")
public class ExercicioController {
	private IComandosExercicio comandos;
	private EntityMapperDomainExercicio mapper;
	
	public ExercicioController(IComandosExercicio comandos, EntityMapperDomainExercicio mapper) {
		this.comandos = comandos;
		this.mapper = mapper;
	}
	
	@PostMapping("/cadastrar")
	public CadastraExercicioDto cadastraExercicio(@RequestBody CadastraExercicioDto dto) {
		
		ExerciciosDomain exercicio =  this.comandos.cadastraExercicio(this.mapper.converteDtoParaDominio(dto));
		
		CadastraExercicioDto dtoExer = this.mapper.converteDominioParaDto(exercicio);
		
		return dtoExer;
	}
	
}
