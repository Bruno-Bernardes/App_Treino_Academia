package com.br.academiaApp.app_academia.treino.adapters.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.br.academiaApp.app_academia.exerciciosEscolhidos.adapters.mappers.EntityMapperDomainEscolhidos;
import com.br.academiaApp.app_academia.exerciciosEscolhidos.aplication.ports.input.IComandosEscolhidos;
import com.br.academiaApp.app_academia.treino.adapters.mappers.CadastroTreinoDto;
import com.br.academiaApp.app_academia.treino.adapters.mappers.EntityMapperDomainTreino;
import com.br.academiaApp.app_academia.treino.aplication.ports.input.IComandosTreino;
import com.br.academiaApp.app_academia.treino.domain.TreinoDomain;

@Controller
@RequestMapping("/treino")
public class TreinoController {
	private IComandosTreino treino;
	private IComandosEscolhidos escolhidos;
	private EntityMapperDomainTreino mapperTreino;
	private EntityMapperDomainEscolhidos mapperEscolhido;
	
	@PostMapping("/cadastra")
	public void cadastraTreino(@RequestBody CadastroTreinoDto dto, Authentication autenticacao ) {
		
		
		TreinoDomain id = treino.cadastraTreino(this.mapperTreino.converteDtoParaDominio(dto), null);
		
		escolhidos.cadastraExercicioEscolhido(this.mapperEscolhido.converteDtoParaDominio(dto.escolhidos(), id.getId()));
		
	}
	
}