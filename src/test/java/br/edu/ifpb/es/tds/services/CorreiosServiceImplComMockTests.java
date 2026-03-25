package br.edu.ifpb.es.tds.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import br.edu.ifpb.es.tds.services.impl.CorreiosServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;

import br.edu.ifpb.es.tds.TecnicasDeTesteException;
import br.edu.ifpb.es.tds.model.EnderecoDTO;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class CorreiosServiceImplComMockTests {

	private CorreiosServiceImpl correios;

	@Mock
	private AtendeCliente mockAtendeCliente;

	@Mock
	private FormatadorEndereco mockFormatadorEndereco;

	@BeforeEach
	public void setUp() {
		correios = new CorreiosServiceImpl(mockAtendeCliente, mockFormatadorEndereco);

		// OBS: Alguns CEPs de Monteiro: 58500000, 58500970, 58500974, 58500975, 58500976
	}

	private EnderecoDTO getEndereco(String cep, String end, String bairro, String cidade, String uf) {
		EnderecoDTO dto = new EnderecoDTO(bairro, cep, cidade, end, uf);
		return dto;
	}

	@Test
	public void recuperarEnderecoCompletoFormatadoDeCepGenerico() throws Exception {
		// Preparar
		final String cep = "58500000";
		final String cidade = "Monteiro";
		final String uf = "PB";

		EnderecoDTO dto = getEndereco(cep, null, null, cidade, uf);
		when(mockAtendeCliente.consultaCEP(cep)).thenReturn(dto);
		when(mockFormatadorEndereco.formatar(dto)).thenReturn("Monteiro, PB, 58500000");

		// Executar
		String recebido = correios.recuperarEnderecoCompletoFormatado(cep);

		// Checar
		assertEquals("Monteiro, PB, 58500000", recebido);
		verify(mockAtendeCliente).consultaCEP(cep);
		verify(mockFormatadorEndereco).formatar(dto);
	}

	@Test
	public void recuperarEnderecoCompletoFormatadoDeCepMaisEspecifico() throws Exception {
		// Preparar
		final String cep = "58500970";
		final String end = "Rua Getúlio Vargas 11";
		final String bairro = "Centro";
		final String cidade = "Monteiro";
		final String uf = "PB";

		EnderecoDTO dto = getEndereco(cep, end, bairro, cidade, uf);
		when(mockAtendeCliente.consultaCEP(cep)).thenReturn(dto);
		when(mockFormatadorEndereco.formatar(dto))
				.thenReturn("Rua Getúlio Vargas 11, Centro, Monteiro, PB, 58500970");

		// Executar
		String recebido = correios.recuperarEnderecoCompletoFormatado(cep);

		// Checar
		assertEquals("Rua Getúlio Vargas 11, Centro, Monteiro, PB, 58500970", recebido);
		verify(mockAtendeCliente).consultaCEP(cep);
		verify(mockFormatadorEndereco).formatar(dto);
	}

	@Test
	public void recuperarEnderecoCompletoCepInvalidoNaoDigito() throws Exception {
		// Preparar
		final String cep = "5850097a";

		when(mockAtendeCliente.consultaCEP(cep)).thenThrow(new IllegalArgumentException(String.format("CEP inválido: %s", cep)));

		// Executar
		assertThrows(TecnicasDeTesteException.class, () -> {
			correios.recuperarEnderecoCompletoFormatado(cep);
		});
	}

	@Test
	public void recuperarEnderecoCompletoCepInvalidoQuantDigitosErrada() throws Exception {
		// Preparar
		final String cep = "585009700";

		when(mockAtendeCliente.consultaCEP(cep)).thenThrow(new IllegalArgumentException(String.format("CEP inválido: %s", cep)));

		// Executar
		assertThrows(TecnicasDeTesteException.class, () -> {
			correios.recuperarEnderecoCompletoFormatado(cep);
		});
	}

	@Test
	public void recuperarEnderecosCompletosFormatadosDeVariosCeps() throws Exception {
		// Preparar

		// CEP 1
		final String cep1 = "58500000";
		final String cidade1 = "Monteiro";
		final String uf1 = "PB";

		EnderecoDTO dto1 = getEndereco(cep1, null, null, cidade1, uf1);
		when(mockAtendeCliente.consultaCEP(cep1)).thenReturn(dto1);
		when(mockFormatadorEndereco.formatar(dto1)).thenReturn("Monteiro, PB, 58500000");

		// CEP 2
		final String cep2 = "58500970";
		final String end2 = "Rua Getúlio Vargas 11";
		final String bairro2 = "Centro";
		final String cidade2 = "Monteiro";
		final String uf2 = "PB";

		EnderecoDTO dto2 = getEndereco(cep2, end2, bairro2, cidade2, uf2);
		when(mockAtendeCliente.consultaCEP(cep2)).thenReturn(dto2);
		when(mockFormatadorEndereco.formatar(dto2))
				.thenReturn("Rua Getúlio Vargas 11, Centro, Monteiro, PB, 58500970");

		// Executar
		List<String> recebido = correios.recuperarEnderecosCompletosFormatados(cep1, cep2);

		// Checar
		List<String> esperado = Arrays.asList("Monteiro, PB, 58500000", "Rua Getúlio Vargas 11, Centro, Monteiro, PB, 58500970");
		assertEquals(esperado, recebido);
		verify(mockAtendeCliente).consultaCEP(cep1);
		verify(mockAtendeCliente).consultaCEP(cep2);
		verify(mockFormatadorEndereco).formatar(dto1);
		verify(mockFormatadorEndereco).formatar(dto2);
	}

}
