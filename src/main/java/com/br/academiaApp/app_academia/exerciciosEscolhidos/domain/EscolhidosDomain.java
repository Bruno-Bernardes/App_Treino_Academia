package com.br.academiaApp.app_academia.exerciciosEscolhidos.domain;

public class EscolhidosDomain {
	private Long id;
	private int series;
	private int repeticoes;
	private Boolean exercicio_concluido;
	private Long id_exercicio;
	private Long id_treino;
	
	public EscolhidosDomain(int series, int repeticoes, Long id_exercicio, Long id_treino) {
		this.series = series;
		this.repeticoes = repeticoes;
		this.id_exercicio = id_exercicio;
		this.id_treino = id_treino;
	}

	public Long getId() {
		return id;
	}

	public int getSeries() {
		return series;
	}

	public int getRepeticoes() {
		return repeticoes;
	}

	public Boolean getExercicio_concluido() {
		return exercicio_concluido;
	}

	public Long getId_exercicio() {
		return id_exercicio;
	}

	public Long getId_treino() {
		return id_treino;
	}
	
	
	
	
}