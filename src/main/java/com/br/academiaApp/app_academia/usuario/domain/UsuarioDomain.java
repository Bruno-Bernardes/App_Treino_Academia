package com.br.academiaApp.app_academia.usuario.domain;

import java.time.LocalDate;

import com.br.academiaApp.app_academia.usuario.domain.exception.DomainUsuarioException;

public class UsuarioDomain {
	
	private String nome;
	private int idade;
	private String email;
	private LocalDate data_nascimento;
	private String senha;
	
	public UsuarioDomain() {
		
	}
	
	public UsuarioDomain(String nome,String email, LocalDate data_nascimento, String senha) {
		
		this.nome = this.validaNome(nome.toLowerCase());
		
		this.idade = this.converteDataNascimentoParaIdade(data_nascimento);//pega a data de nascimento e transforma na idade 
		
		this.email = this.validaEmail(email.toLowerCase());
		
		this.data_nascimento = this.validaDataNascimento(data_nascimento);
		
		this.senha = this.validaSenha(senha);
	}
	
	private String validaNome(String nome) {
		
		if(nome.length() > 60) {
			throw new DomainUsuarioException("Nome muito longo");
		}
		if(nome.length() < 3) {
			throw new DomainUsuarioException("Nome muito curto");
		}
		if(!nome.matches("[a-zA-ZÀ-ú ]+")) {
			throw new DomainUsuarioException("O nome contem numeros");
		}
		
		return nome;
	}
	
	private LocalDate validaDataNascimento(LocalDate data) {
		if(!(LocalDate.now().getYear() - data.getYear() >= 14)) {
			throw new DomainUsuarioException("Idade inferior a 14");
		}
		
		return data;
	}
	
	private String validaEmail(String email) {
		if(!(email.length() < 100)) {
			throw new DomainUsuarioException("O email precisa ter menos que 100 caracteres");
		}
		if (!email.matches(".*@.*")) {
			throw new DomainUsuarioException("Deve conter @");
		}
			
		return email;
	}
	
	private String validaSenha(String senha) {
		
		if(!senha.matches(".*[A-Z].*")) {
			throw new DomainUsuarioException("Senha deve ter pelo menos uma letra maiúscula");
		}
		if(!senha.matches(".*[0-9].*")) {
			throw new DomainUsuarioException("Senha deve ter pelo menos um número");
		}
		if(!senha.matches(".*[!@#$%^&*()_+\\-=\\[\\]{}|;':\",./<>?].*")) {
			throw new DomainUsuarioException("Senha deve ter pelo menos um caractere especial");
		}
		if(senha.length() < 6) {
			throw new DomainUsuarioException("A senha deve ter 6 caracteres");
		}
		
		return senha;
	}
	
	private int converteDataNascimentoParaIdade(LocalDate data_nascimento) {
		return LocalDate.now().getYear() - data_nascimento.getYear();
	}
	
	public void setNome(String nome) {
		
		this.nome = this.validaNome(nome.toLowerCase());
	}
	
	public void setData_nascimento(LocalDate data_nascimento) {
		
		this.data_nascimento = this.validaDataNascimento(data_nascimento);
		this.idade = this.converteDataNascimentoParaIdade(data_nascimento);
	}

	public void setSenha(String senha) {
		this.senha = this.validaSenha(senha);
	}

	public void setEmail(String email) {
		this.email = this.validaEmail(email);
	}

	public String getNome() {
		return nome;
	}

	public int getIdade() {
		return idade;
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