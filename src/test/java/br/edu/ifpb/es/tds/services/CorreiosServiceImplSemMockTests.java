package br.edu.ifpb.es.tds.services;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import br.edu.ifpb.es.tds.services.impl.AtendeClienteImpl;
import br.edu.ifpb.es.tds.services.impl.CorreiosServiceImpl;
import br.edu.ifpb.es.tds.services.impl.FormatadorEnderecoConcatenado;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.edu.ifpb.es.tds.TecnicasDeTesteException;
import org.junit.jupiter.api.Timeout;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClient;

public class CorreiosServiceImplSemMockTests {
	
	private CorreiosServiceImpl correios;
	
	@BeforeEach
	public void setUp() {
		RestClient restClient = RestClient.builder()
				.baseUrl("https://brasilapi.com.br/api/cep/v1")
				.messageConverters(converters -> converters.add(new MappingJackson2HttpMessageConverter()))
				.build();
		AtendeClienteImpl atendeCliente = new AtendeClienteImpl(restClient);
		FormatadorEndereco formatadorEndereco = new FormatadorEnderecoConcatenado(",");
		
		correios = new CorreiosServiceImpl(atendeCliente, formatadorEndereco);
	}

	@Test
	@Timeout(value = 60, unit = TimeUnit.SECONDS)
	public void recuperarEnderecoCompletoFormatadoDeCepGenerico() throws Exception {
		// Preparar
		final String cep = "58500000";
		
		// Executar
		String recebido = correios.recuperarEnderecoCompletoFormatado(cep);
		
		// Checar
		assertEquals("Monteiro, PB, 58500000", recebido);
	}

	@Test
	@Timeout(value = 60, unit = TimeUnit.SECONDS)
	public void recuperarEnderecoCompletoFormatadoDeCepMaisEspecifico() throws Exception {
		// Preparar
		final String cep = "58500970";
		
		// Executar
		String recebido = correios.recuperarEnderecoCompletoFormatado(cep);
		
		// Checar
		assertEquals("Rua Getúlio Vargas 11, Centro, Monteiro, PB, 58500970", recebido);
	}

	@Test
	@Timeout(value = 60, unit = TimeUnit.SECONDS)
	public void recuperarEnderecoCompletoCepInvalidoNaoDigito() throws Exception {
		// Preparar
		final String cep = "5850097a";
		
		// Executar
		assertThrows(TecnicasDeTesteException.class, () -> {
			correios.recuperarEnderecoCompletoFormatado(cep);
		});
	}

	@Test
	@Timeout(value = 60, unit = TimeUnit.SECONDS)
	public void recuperarEnderecoCompletoCepInvalidoQuantDigitosErrada() throws Exception {
		// Preparar
		final String cep = "585009700";
		
		// Executar
		assertThrows(TecnicasDeTesteException.class, () -> {
			correios.recuperarEnderecoCompletoFormatado(cep);
		});
	}
	
	@Test
	@Timeout(value = 60, unit = TimeUnit.SECONDS)
	public void recuperarEnderecosCompletosFormatadosDeVariosCeps() throws Exception {
		// Preparar
		
		// CEP 1
		final String cep1 = "58500000";
		
		// CEP 2
		final String cep2 = "58500970";
		
		// Executar
		List<String> recebido = correios.recuperarEnderecosCompletosFormatados(cep1, cep2);
		
		// Checar
		List<String> esperado = Arrays.asList("Monteiro, PB, 58500000", "Rua Getúlio Vargas 11, Centro, Monteiro, PB, 58500970");
		assertEquals(esperado, recebido);
		
	}
	
}
