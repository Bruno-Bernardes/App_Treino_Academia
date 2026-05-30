package com.br.academiaApp.app_academia.usuario.infra.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.academiaApp.app_academia.usuario.infra.persistence.entity.UsuarioEntidade;

public interface RepositorioUsuario extends JpaRepository<UsuarioEntidade, Long>{

}
