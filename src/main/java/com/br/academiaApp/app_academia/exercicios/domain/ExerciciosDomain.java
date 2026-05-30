package com.br.academiaApp.app_academia.exercicios.domain;



import java.util.List;

import com.br.academiaApp.app_academia.exercicios.domain.enums.Nivel_Dificuldade;
import com.br.academiaApp.app_academia.exercicios.domain.exception.DomainExercicioException;

public class ExerciciosDomain {
	private Long id;
	private String nome;
	private String descricao;
	private String url_video;
	private Nivel_Dificuldade nivel_dificuldade;
	private int series;
	private int repeticoes;
	private String tempo_descanso;
	private int numero_do_equipamento;
	private List<Grupo_muscular_principal> principal;
	private List<Grupo_muscular_secundario> secundario;
	
	public ExerciciosDomain() {}
	

	public ExerciciosDomain(String nome, String descricao, String url_video, Nivel_Dificuldade nivel_dificuldade, int series, int repeticoes,
			String tempo_descanso, int numero_do_equipamento) {

		this.nome = this.validaNome(nome.toUpperCase());
		this.descricao = descricao;
		this.url_video = url_video;
		this.nivel_dificuldade = nivel_dificuldade;
		this.series = series;
		this.repeticoes = repeticoes;
		this.tempo_descanso = tempo_descanso;
		this.numero_do_equipamento = numero_do_equipamento;
	}
	
	
	
	public ExerciciosDomain(String nome, String descricao, String url_video, Nivel_Dificuldade nivel_dificuldade,
			int series, int repeticoes, String tempo_descanso, int numero_do_equipamento,
			List<Grupo_muscular_principal> principal, List<Grupo_muscular_secundario> secundario) {
		
		this.nome = nome;
		this.descricao = descricao;
		this.url_video = url_video;
		this.nivel_dificuldade = nivel_dificuldade;
		this.series = series;
		this.repeticoes = repeticoes;
		this.tempo_descanso = tempo_descanso;
		this.numero_do_equipamento = numero_do_equipamento;
		this.principal = principal;
		this.secundario = secundario;
	}


	private String validaNome(String nome) {
		
		if(!(nome.length() < 100)) {
			throw new DomainExercicioException("Nome com mais de 100 caracteres");
		}
		
		return nome;
	}
	

	//SET
	
	
	public void setPrincipal(List<Grupo_muscular_principal> principal) {
		this.principal = principal;
	}


	public void setSecundario(List<Grupo_muscular_secundario> secundario) {
		this.secundario = secundario;
	}

	public void setNome(String nome) {
		this.nome = this.validaNome(nome.toUpperCase());
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}


	public void setUrl_video(String url_video) {
		this.url_video = url_video;
	}


	public void setNivel_dificuldade(Nivel_Dificuldade nivel_dificuldade) {
		this.nivel_dificuldade = nivel_dificuldade;
	}



	public void setSeries(int series) {
		this.series = series;
	}


	public void setRepeticoes(int repeticoes) {
		this.repeticoes = repeticoes;
	}


	public void setTempo_descanso(String tempo_descanso) {
		this.tempo_descanso = tempo_descanso;
	}


	public void setNumero_do_equipamento(int numero_do_equipamento) {
		this.numero_do_equipamento = numero_do_equipamento;
	}

	//GET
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


	public List<Grupo_muscular_principal> getPrincipal() {
		return principal;
	}


	public List<Grupo_muscular_secundario> getSecundario() {
		return secundario;
	}

	
	

}