package com.br.academiaApp.app_academia.exercicios.aplication.ports.output;

import com.br.academiaApp.app_academia.exercicios.domain.ExerciciosDomain;
import com.br.academiaApp.app_academia.exercicios.domain.Grupo_muscular_principal;
import com.br.academiaApp.app_academia.exercicios.domain.Grupo_muscular_secundario;

public interface ExercicioRepository {

	Long save(ExerciciosDomain exercicio);
	
	void save(Grupo_muscular_principal princ);
	
	void save(Grupo_muscular_secundario sec);
}