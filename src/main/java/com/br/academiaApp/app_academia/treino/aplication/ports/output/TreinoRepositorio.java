package com.br.academiaApp.app_academia.treino.aplication.ports.output;

import com.br.academiaApp.app_academia.treino.domain.TreinoDomain;

public interface TreinoRepositorio{
	Long save(TreinoDomain domain);
}
