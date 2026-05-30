package com.br.academiaApp.app_academia.treino.adapters.mappers;

import java.util.List;

import com.br.academiaApp.app_academia.exerciciosEscolhidos.adapters.mappers.CadastraEscolhidosDto;
import com.br.academiaApp.app_academia.treino.domain.enums.TipoTreino;

public record CadastroTreinoDto(TipoTreino tipo,List<CadastraEscolhidosDto> escolhidos ) {

}