package com.br.academiaApp.app_academia.exerciciosEscolhidos.aplication.ports.output;

import com.br.academiaApp.app_academia.exerciciosEscolhidos.domain.EscolhidosDomain;

public interface EscolhidosRepositorio {
	
	void save(EscolhidosDomain domain);
}