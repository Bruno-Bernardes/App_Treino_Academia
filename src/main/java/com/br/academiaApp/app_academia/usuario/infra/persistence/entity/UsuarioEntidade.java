package com.br.academiaApp.app_academia.usuario.infra.persistence.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class UsuarioEntidade {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "idade", nullable = false)
	private int idade;
	@Column(name = "nome", nullable = false, unique = true)
	private String nome;
	@Column(name = "email", nullable = false, unique = true)
	private String email;
	@Column(name = "data_nascimento", nullable = false)
	private LocalDate data_nascimento;
	@Column(name = "senha", nullable = false)
	private String senha;
	
	public UsuarioEntidade(int idade, String nome, String email, LocalDate data_nascimento, String senha) {
		this.idade = idade;
		this.nome = nome;
		this.email = email;
		this.data_nascimento = data_nascimento;
		this.senha = senha;
	}

	public int getIdade() {
		return idade;
	}

	public String getNome() {
		return nome;
	}

	public String getEmail() {
		return email;
	}

	public LocalDate getData_nascimento() {
		return data_nascimento;
	}

	public String getSenha() {
		return senha;
	}	
}