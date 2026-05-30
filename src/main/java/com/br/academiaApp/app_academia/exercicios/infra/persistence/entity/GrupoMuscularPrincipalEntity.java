package com.br.academiaApp.app_academia.exercicios.infra.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class GrupoMuscularPrincipalEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "MusculoPrincipal", nullable = false, unique = true)
	private String grupo_muscular_principal;
	private Long id_exercicio;
	
	public GrupoMuscularPrincipalEntity(String grupo_muscular_principal, Long id_exercicio) {
		this.grupo_muscular_principal = grupo_muscular_principal;
		this.id_exercicio = id_exercicio;
	}

	public String getGrupo_muscular_principal() {
		return grupo_muscular_principal;
	}
	
	
}