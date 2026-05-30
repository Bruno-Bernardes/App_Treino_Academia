package com.br.academiaApp.app_academia.treino.aplication.ports.input;

import com.br.academiaApp.app_academia.treino.domain.TreinoDomain;

public interface IComandosTreino {
	
	TreinoDomain cadastraTreino(TreinoDomain treino, Long id);
}