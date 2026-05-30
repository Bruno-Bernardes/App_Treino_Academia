package com.br.academiaApp.app_academia.exerciciosEscolhidos.aplication.use_case;

import java.util.List;

import com.br.academiaApp.app_academia.exerciciosEscolhidos.aplication.ports.input.IComandosEscolhidos;
import com.br.academiaApp.app_academia.exerciciosEscolhidos.aplication.ports.output.EscolhidosRepositorio;
import com.br.academiaApp.app_academia.exerciciosEscolhidos.domain.EscolhidosDomain;

public class CadastraEscolhidos implements IComandosEscolhidos{
	private EscolhidosRepositorio repo;
	
	public CadastraEscolhidos(EscolhidosRepositorio repo) {
		this.repo = repo;
	}
	
	
	@Override
	public List<EscolhidosDomain> cadastraExercicioEscolhido(List<EscolhidosDomain> domain) {
		
		
		
		return domain;
	}


}