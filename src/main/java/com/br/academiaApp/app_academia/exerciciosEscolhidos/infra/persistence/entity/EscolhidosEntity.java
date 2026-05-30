package com.br.academiaApp.app_academia.exerciciosEscolhidos.infra.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EscolhidosEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private int series;
	private int repeticoes;
	private Boolean exercicio_concluido;
	private Long id_exercicio;
	private Long id_treino;
	
	public EscolhidosEntity(int series, int repeticoes, Boolean exercicio_concluido, Long id_exercicio,Long id_treino) {
		this.series = series;
		this.repeticoes = repeticoes;
		this.exercicio_concluido = exercicio_concluido;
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