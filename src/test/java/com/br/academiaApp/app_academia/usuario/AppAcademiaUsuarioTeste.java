package com.br.academiaApp.app_academia.usuario;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.br.academiaApp.app_academia.usuario.domain.UsuarioDomain;
import com.br.academiaApp.app_academia.usuario.domain.exception.DomainUsuarioException;

@SpringBootApplication
public class AppAcademiaUsuarioTeste {
	
	private UsuarioDomain usuario = new UsuarioDomain();
	
	//none
	
	@Test
	@DisplayName("Caso o nome passe de 60 caracteres é para gerar a exception DomainException e a mensagem de erro")
	void deveLancarExecaoSePassarDe60Caracteres() {
		try {
			usuario.setNome("a".repeat(100));
			fail();
		}catch(DomainUsuarioException ex) {
			assertEquals("Nome muito longo", ex.getMessage());
		}
	}
	
	@Test
	@DisplayName("Caso o nome tenha numeros é para gerar uma exception e gerar um texto de erro")
	void deveLancarErroSeTiverNumero() {
		try {
			usuario.setNome("a1".repeat(10));
			fail();
		}catch(DomainUsuarioException ex) {
			assertEquals("O nome contem numeros", ex.getMessage());
		}
	}
	
	@Test
	@DisplayName("confirma se o nome está minusculo")
	void verificaSeNomeEstaMinusculo() {
		usuario.setNome("BRUNO");
		assertEquals("bruno", usuario.getNome());
	}
	
	//data de nascimento
	
	@Test
	@DisplayName("Verifica se a data de nascimento foi convertida para a idade")
	void testeDoConversorDeIdade() {
		usuario.setData_nascimento(LocalDate.of(2006, 01, 07));
		
		assertEquals(20, usuario.getIdade());
	}
	
	//idade
	
	@Test
	@DisplayName("Verifica se a idade do usuario é maior que 14, se não for é para gerar erro")
	void daErroSeIdadeForMenorQue14() {
		try {
			usuario.setData_nascimento(LocalDate.of(2016, 01, 07));
			fail();
		}catch(DomainUsuarioException ex) {
			assertEquals("Idade inferior a 14", ex.getMessage());
		}
	}
	
	//senhas
	
	@Test
	@DisplayName("Verifica se a senha tem 1 letra maiuscula no minimo")
	void verificaSeTemLetraMaiusculaAsenha() {
	
		try {
			usuario.setSenha("bruno1@");
			fail();
		}catch(DomainUsuarioException ex) {
			assertEquals("Senha deve ter pelo menos uma letra maiúscula", ex.getMessage());
		}
	}
	
	
	@Test
	@DisplayName("Verifica se a senha tem 1 numero")
	void verificaSeTemNumeroNaSenha() {
	
		try {
			usuario.setSenha("Bruno@");
			fail();
		}catch(DomainUsuarioException ex) {
			assertEquals("Senha deve ter pelo menos um número", ex.getMessage());
		}
	}
	
	@Test
	@DisplayName("Verifica se a senha tem 1 caractere especial")
	void verificaSeTemCaractereEspecial() {
	
		try {
			usuario.setSenha("Bruno1");
			fail();
		}catch(DomainUsuarioException ex) {
			assertEquals("Senha deve ter pelo menos um caractere especial", ex.getMessage());
		}
	}
	
	
	@Test
	@DisplayName("Precisa dar erro pois tem menos que 6 caracteres")
	void verificaSeSenhaTemCaracteresSuficientes() {
		try {
			usuario.setSenha("B1@");
			fail();
		}catch(DomainUsuarioException ex) {
			assertEquals("A senha deve ter 6 caracteres", ex.getMessage());
		}
	}
	
	//email
	@Test
	void verificaSeEmailTemArroba() {
		try {
			usuario.setEmail("brunogmail.com");
			fail();
		}catch(DomainUsuarioException ex) {
			assertEquals("Deve conter @", ex.getMessage());
		}
	}
}
