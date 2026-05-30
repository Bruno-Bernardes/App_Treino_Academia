package com.br.academiaApp.app_academia.exercicios.infra.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class GrupoMuscularSecundarioEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "MusculoSecundario", nullable = false, unique = true)
	private String grupo_muscular_secundario;
	private Long id_exercicio;
	
	public GrupoMuscularSecundarioEntity(String grupo_muscular_secundario, Long id_exercicio) {
		this.grupo_muscular_secundario = grupo_muscular_secundario;
		this.id_exercicio = id_exercicio;
	}

	public String getGrupo_muscular_secundario() {
		return grupo_muscular_secundario;
	}
	
	
}