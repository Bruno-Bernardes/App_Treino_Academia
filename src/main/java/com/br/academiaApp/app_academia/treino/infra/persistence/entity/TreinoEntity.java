package com.br.academiaApp.app_academia.treino.infra.persistence.entity;

import java.time.LocalDate;

import com.br.academiaApp.app_academia.treino.domain.enums.TipoTreino;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class TreinoEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Enumerated(EnumType.STRING)
	private TipoTreino tipoTreino;
	private Boolean exercicio_concluido;
	private LocalDate ultimo_dia_feito;
	
	
	public TreinoEntity(TipoTreino tipoTreino) {
		this.tipoTreino = tipoTreino;
	}


	public TipoTreino getTipoTreino() {
		return tipoTreino;
	}


	public Long getId() {
		return id;
	}
	
	
	
}