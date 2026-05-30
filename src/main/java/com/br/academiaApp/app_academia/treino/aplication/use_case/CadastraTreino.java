package com.br.academiaApp.app_academia.treino.aplication.use_case;

import com.br.academiaApp.app_academia.treino.aplication.ports.input.IComandosTreino;
import com.br.academiaApp.app_academia.treino.aplication.ports.output.TreinoRepositorio;
import com.br.academiaApp.app_academia.treino.domain.TreinoDomain;

public class CadastraTreino implements IComandosTreino{
	private TreinoRepositorio repo;
	
	@Override
	public TreinoDomain cadastraTreino(TreinoDomain treino, Long id) {
		
		Long idTreino = this.repo.save(treino);
		
		treino.setId(idTreino);
		
		return treino;
		
	}
}