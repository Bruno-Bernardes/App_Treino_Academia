package com.br.academiaApp.app_academia.usuario.aplication.ports.input;


import com.br.academiaApp.app_academia.usuario.domain.UsuarioDomain;

public interface IComandosUsuario {

	UsuarioDomain cadastraUsuario(UsuarioDomain usuario);
	
	void atualizarSenha();
	
	void atualizarEmail();
	
	void deleterConta();
	
	void listarInfUsuario();
}