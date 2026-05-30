package com.br.academiaApp.app_academia.usuario.adapters.gateways;

import com.br.academiaApp.app_academia.usuario.adapters.mappers.EntityMapperDomainUsuario;
import com.br.academiaApp.app_academia.usuario.aplication.ports.output.UserRepository;
import com.br.academiaApp.app_academia.usuario.domain.UsuarioDomain;
import com.br.academiaApp.app_academia.usuario.infra.persistence.entity.UsuarioEntidade;
import com.br.academiaApp.app_academia.usuario.infra.persistence.repository.RepositorioUsuario;

public class RepositorioUsuarioImp implements UserRepository{
	private RepositorioUsuario repo;
	private EntityMapperDomainUsuario mapper;
	
	public RepositorioUsuarioImp(RepositorioUsuario repo, EntityMapperDomainUsuario mapper) {
		this.repo = repo;
		this.mapper = mapper;
	}
	
	@Override
	public void save(UsuarioDomain usuario) {
		UsuarioEntidade entidade = this.mapper.converteDominioParaEntidade(usuario);
		
		this.repo.save(entidade);
	}

	@Override
	public void findById(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteById(Long id) {
		// TODO Auto-generated method stub
		
	}

}
