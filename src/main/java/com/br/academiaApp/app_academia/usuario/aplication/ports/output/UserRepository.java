package com.br.academiaApp.app_academia.usuario.aplication.ports.output;

import com.br.academiaApp.app_academia.usuario.domain.UsuarioDomain;

public interface UserRepository {
	
	void save(UsuarioDomain usuario);
	
	void findById(Long id);
	
	void deleteById(Long id);
}