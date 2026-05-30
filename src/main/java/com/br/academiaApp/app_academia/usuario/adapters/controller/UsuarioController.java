package com.br.academiaApp.app_academia.usuario.adapters.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.br.academiaApp.app_academia.usuario.adapters.mappers.CadastraUsuarioDTO;
import com.br.academiaApp.app_academia.usuario.adapters.mappers.EntityMapperDomainUsuario;
import com.br.academiaApp.app_academia.usuario.aplication.ports.input.IComandosUsuario;
import com.br.academiaApp.app_academia.usuario.domain.UsuarioDomain;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {
	
	private IComandosUsuario comandos;
	private EntityMapperDomainUsuario mapper;
	
	public UsuarioController(IComandosUsuario comandos, EntityMapperDomainUsuario mapper) {
		this.comandos = comandos;
		this.mapper = mapper;
	}
	
	
	@PostMapping("/cadastra")
	public void cadastraUsuario(@RequestBody CadastraUsuarioDTO dto) {
		UsuarioDomain usuario = this.comandos.cadastraUsuario(this.mapper.converteDtoParaDomain(dto));
				
	}
	
}
