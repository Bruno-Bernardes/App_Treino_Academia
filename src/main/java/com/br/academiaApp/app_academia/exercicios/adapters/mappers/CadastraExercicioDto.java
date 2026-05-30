package com.br.academiaApp.app_academia.exercicios.adapters.mappers;

import java.util.List;

import com.br.academiaApp.app_academia.exercicios.domain.enums.Nivel_Dificuldade;

public record CadastraExercicioDto(String nome, String descricao, String url_video, Nivel_Dificuldade nivel_dificuldade, int series, int repeticoes,
		String tempo_descanso, int numero_do_equipamento, List<MuscularPrincipalDto> principal, List<MuscularSecundarioDto> secundario) {

}