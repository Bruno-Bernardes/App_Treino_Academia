package com.br.academiaApp.app_academia.exercicios.domain;

public class Grupo_muscular_secundario {
	private String grupo_muscular_secundario;
	private Long id_exercicio;
	public Grupo_muscular_secundario(String musculo) {
		this.grupo_muscular_secundario = musculo.toUpperCase();
	}

	public String getGrupo_muscular_secundario() {
		return grupo_muscular_secundario;
	}

	public void setGrupo_muscular_secundario(String grupo_muscular_secundario) {
		this.grupo_muscular_secundario = grupo_muscular_secundario;
	}
	
	
	public Long getId_exercicio() {
		return id_exercicio;
	}

	public void setId_exercicio(Long id_exercicio) {
		this.id_exercicio = id_exercicio;
	}

	@Override
	public String toString() {
		return "Grupo_muscular_secundario [grupo_muscular_secundario=" + grupo_muscular_secundario + "]";
	}
	
	
}
