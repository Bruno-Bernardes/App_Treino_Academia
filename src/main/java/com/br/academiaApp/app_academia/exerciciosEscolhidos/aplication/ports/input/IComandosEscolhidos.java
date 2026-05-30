package com.br.academiaApp.app_academia.exerciciosEscolhidos.aplication.ports.input;

import java.util.List;

import com.br.academiaApp.app_academia.exerciciosEscolhidos.domain.EscolhidosDomain;

public interface IComandosEscolhidos {

	List<EscolhidosDomain> cadastraExercicioEscolhido(List<EscolhidosDomain> domain);
}