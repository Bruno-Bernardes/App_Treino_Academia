package com.br.academiaApp.app_academia.usuario.aplication.use_case;


import com.br.academiaApp.app_academia.usuario.aplication.ports.input.IComandosUsuario;
import com.br.academiaApp.app_academia.usuario.aplication.ports.output.UserRepository;
import com.br.academiaApp.app_academia.usuario.domain.UsuarioDomain;

public class CadastraUsuario implements IComandosUsuario {
	private UserRepository repository;
	
	
	private CadastraUsuario(UserRepository repository) {
		this.repository = repository;
		
	}
	
	
	@Override
	public UsuarioDomain cadastraUsuario(UsuarioDomain usuario) {
		
		this.repository.save(usuario);	
		
		return usuario;
	}

	@Override
	public void atualizarSenha() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void atualizarEmail() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleterConta() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void listarInfUsuario() {
		// TODO Auto-generated method stub
		
	}
}