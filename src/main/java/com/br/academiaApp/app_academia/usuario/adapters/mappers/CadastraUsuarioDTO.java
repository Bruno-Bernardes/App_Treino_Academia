package com.br.academiaApp.app_academia.usuario.adapters.mappers;

import java.time.LocalDate;


public record CadastraUsuarioDTO(String nome, String senha, String email, LocalDate data_nascimento) {

}
