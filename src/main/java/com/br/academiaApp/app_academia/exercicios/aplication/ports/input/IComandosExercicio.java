package com.br.academiaApp.app_academia.exercicios.aplication.ports.input;


import com.br.academiaApp.app_academia.exercicios.domain.ExerciciosDomain;

public interface IComandosExercicio {
	
	ExerciciosDomain cadastraExercicio(ExerciciosDomain exercicio);
}
