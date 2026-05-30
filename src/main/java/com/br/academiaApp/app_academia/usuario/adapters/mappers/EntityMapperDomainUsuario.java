package com.br.academiaApp.app_academia.usuario.adapters.mappers;

import com.br.academiaApp.app_academia.usuario.domain.UsuarioDomain;
import com.br.academiaApp.app_academia.usuario.infra.persistence.entity.UsuarioEntidade;

public class EntityMapperDomainUsuario {

	public UsuarioEntidade converteDominioParaEntidade(UsuarioDomain dominio) {
		return new UsuarioEntidade(dominio.getIdade(), dominio.getNome(), dominio.getEmail(), dominio.getData_nascimento(), dominio.getSenha());
	}
	
	public UsuarioDomain converteEntidadeParaDominio(UsuarioEntidade entidade) {
		return new UsuarioDomain(entidade.getNome(), entidade.getEmail(), entidade.getData_nascimento(), entidade.getSenha());
	}
	
	public UsuarioDomain converteDtoParaDomain(CadastraUsuarioDTO dto) {
		return new UsuarioDomain(dto.nome(), dto.email(),dto.data_nascimento(),dto.senha());
	}
	
	public CadastraUsuarioDTO converteDomainParaDtoCadastro(UsuarioDomain domain) {
		return new CadastraUsuarioDTO(domain.getNome(), domain.getSenha(), domain.getEmail(), domain.getData_nascimento());
	}
}