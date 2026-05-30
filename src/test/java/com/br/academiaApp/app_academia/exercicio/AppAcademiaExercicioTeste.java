package com.br.academiaApp.app_academia.exercicio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.br.academiaApp.app_academia.exercicios.domain.ExerciciosDomain;
import com.br.academiaApp.app_academia.exercicios.exception.DomainExercicioException;

@SpringBootApplication
public class AppAcademiaExercicioTeste {
	
	ExerciciosDomain exercicio = new ExerciciosDomain();
	
	@Test
	@DisplayName("Verifica se quando cadastrado o nome do exercicio, o codigo limita a 100 caracteres, se tiver mais de 100 gera um exception")
	void testaNomeComMaisDe100Caracteres() {
		try {
			exercicio.setNome("a".repeat(105));
			fail();
		}catch(DomainExercicioException ex) {
			assertEquals("Nome com mais de 100 caracteres", ex.getMessage());
		}
	}
	
}