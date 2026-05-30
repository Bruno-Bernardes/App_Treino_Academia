package com.br.academiaApp.app_academia.exercicios.infra.persistence.entity;


import com.br.academiaApp.app_academia.exercicios.domain.enums.Nivel_Dificuldade;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ExercicioEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "Nome", nullable = false, unique = true)
	private String nome;
	private String descricao;
	private String url_video;
	@Enumerated(EnumType.STRING)
	private Nivel_Dificuldade nivel_dificuldade;
	private int series;
	private int repeticoes;
	private String tempo_descanso;
	private int numero_do_equipamento;
	
	public ExercicioEntity(String nome, String descricao, String url_video, Nivel_Dificuldade nivel_dificuldade, int series, int repeticoes, 
			String tempo_descanso, int numero_do_equipamento) {
		
		this.nome = nome;
		this.descricao = descricao;
		this.url_video = url_video;
		this.nivel_dificuldade = nivel_dificuldade;
		this.series = series;
		this.repeticoes = repeticoes;
		this.tempo_descanso = tempo_descanso;
		this.numero_do_equipamento = numero_do_equipamento;
	}

	public String getNome() {
		return nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public String getUrl_video() {
		return url_video;
	}

	public Nivel_Dificuldade getNivel_dificuldade() {
		return nivel_dificuldade;
	}

	public int getSeries() {
		return series;
	}

	public int getRepeticoes() {
		return repeticoes;
	}

	public String getTempo_descanso() {
		return tempo_descanso;
	}

	public int getNumero_do_equipamento() {
		return numero_do_equipamento;
	}

	public Long getId() {
		return id;
	}
	
	
}