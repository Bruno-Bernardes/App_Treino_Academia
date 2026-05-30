package com.br.academiaApp.app_academia.exercicios.domain;

public class Grupo_muscular_principal {
	private String nome_musculo_principal;
	private Long id_exercicio;
	
	public Grupo_muscular_principal(String musculo) {
		this.nome_musculo_principal = musculo.toUpperCase();
	}

	public String getNome_musculo_principal() {
		return nome_musculo_principal;
	}

	public void setNome_musculo_principal(String nome_musculo_principal) {
		this.nome_musculo_principal = nome_musculo_principal;
	}
	
	public Long getId_exercicio() {
		return id_exercicio;
	}

	public void setId_exercicio(Long id_exercicio) {
		this.id_exercicio = id_exercicio;
	}

	@Override
	public String toString() {
		return "Grupo_muscular_principal [nome_musculo_principal=" + nome_musculo_principal + "]";
	}
	
	
	
}