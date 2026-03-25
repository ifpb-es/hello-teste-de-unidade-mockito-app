package br.edu.ifpb.es.tds.services.impl;

import java.util.ArrayList;
import java.util.List;

import br.edu.ifpb.es.tds.TecnicasDeTesteException;
import br.edu.ifpb.es.tds.model.EnderecoDTO;
import br.edu.ifpb.es.tds.services.AtendeCliente;
import br.edu.ifpb.es.tds.services.CorreiosService;
import br.edu.ifpb.es.tds.services.FormatadorEndereco;

public class CorreiosServiceImpl implements CorreiosService {

	private final AtendeCliente atendeCliente;

	private final FormatadorEndereco formatadorEndereco;

	public CorreiosServiceImpl(AtendeCliente atendeCliente, FormatadorEndereco formatadorEndereco) {
		this.atendeCliente = atendeCliente;
		this.formatadorEndereco = formatadorEndereco;
	}

	@Override
	public List<String> recuperarEnderecosCompletosFormatados(String... ceps) throws TecnicasDeTesteException {
		List<String> enderecosCompletosFormatados = new ArrayList<>();
		
		for (String cep : ceps) {
			String enderecoCompletoFormatado = recuperarEnderecoCompletoFormatado(cep);
			enderecosCompletosFormatados.add(enderecoCompletoFormatado);
		}
		
		return enderecosCompletosFormatados;
	}
	
	@Override
	public String recuperarEnderecoCompletoFormatado(String cep) throws TecnicasDeTesteException {

		EnderecoDTO dto = buscarEnderecoPeloCep(cep);

		String enderecoCompletoFormatado = formatadorEndereco.formatar(dto);

		return enderecoCompletoFormatado;
	}

	private EnderecoDTO buscarEnderecoPeloCep(String cep) throws TecnicasDeTesteException {
		EnderecoDTO consultaCEP = null;
		try {
			consultaCEP = atendeCliente.consultaCEP(cep);
		} catch (IllegalArgumentException e) {
			throw new TecnicasDeTesteException(e.getMessage(), e);
		}
		return consultaCEP;
	}
}
