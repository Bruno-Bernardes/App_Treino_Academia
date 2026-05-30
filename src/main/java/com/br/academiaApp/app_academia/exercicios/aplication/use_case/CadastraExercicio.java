package com.br.academiaApp.app_academia.exercicios.aplication.use_case;

import com.br.academiaApp.app_academia.exercicios.aplication.ports.input.IComandosExercicio;
import com.br.academiaApp.app_academia.exercicios.aplication.ports.output.ExercicioRepository;
import com.br.academiaApp.app_academia.exercicios.domain.ExerciciosDomain;
import com.br.academiaApp.app_academia.exercicios.domain.Grupo_muscular_principal;
import com.br.academiaApp.app_academia.exercicios.domain.Grupo_muscular_secundario;

public class CadastraExercicio implements IComandosExercicio{
	private	ExercicioRepository repository;
	
	public CadastraExercicio(ExercicioRepository repository) {
		this.repository = repository;
	}
	
	
	@Override
	public ExerciciosDomain cadastraExercicio(ExerciciosDomain exercicio) {
		
		//saves, utilizam de sobrecarga para salvar cada uma das entidades
		
		Long id = this.repository.save(exercicio);
		
		for(Grupo_muscular_principal p: exercicio.getPrincipal()) {
			p.setId_exercicio(id);
			this.repository.save(p);
		}
		
		for(Grupo_muscular_secundario s: exercicio.getSecundario()) {
			s.setId_exercicio(id);
			this.repository.save(s);
		}
		
		return exercicio;
	}

	
}