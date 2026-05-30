package com.br.academiaApp.app_academia.treino.domain;

import java.time.LocalDate;
import com.br.academiaApp.app_academia.treino.domain.enums.TipoTreino;

public class TreinoDomain {

	private Long id;
	private TipoTreino tipoTreino;
	private Boolean exercicio_concluido;
	private LocalDate ultimo_dia_feito;
	private Long id_usuario;
	
	
	
	public TreinoDomain(TipoTreino tipoTreino) {
		this.tipoTreino = tipoTreino;
	}

	public TreinoDomain(TipoTreino tipoTreino, Boolean exercicio_concluido, LocalDate ultimo_dia_feito, Long id_usuario) {
		this.tipoTreino = tipoTreino;
		this.exercicio_concluido = exercicio_concluido;
		this.ultimo_dia_feito = ultimo_dia_feito;
		this.id_usuario = id_usuario;
	}

	
	public Long getId() {
		return id;
	}

	public TipoTreino getTipoTreino() {
		return tipoTreino;
	}

	public Boolean getExercicio_concluido() {
		return exercicio_concluido;
	}

	public LocalDate getUltimo_dia_feito() {
		return ultimo_dia_feito;
	}

	public Long getId_usuario() {
		return id_usuario;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	
	
}