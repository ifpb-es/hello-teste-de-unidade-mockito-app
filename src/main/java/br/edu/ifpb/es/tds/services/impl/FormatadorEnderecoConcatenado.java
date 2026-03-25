package br.edu.ifpb.es.tds.services.impl;

import br.edu.ifpb.es.tds.model.EnderecoDTO;
import br.edu.ifpb.es.tds.services.FormatadorEndereco;

public class FormatadorEnderecoConcatenado implements FormatadorEndereco {

	private String separador;
	
	public FormatadorEnderecoConcatenado(String separador) {
		this.separador = separador;
	}
	
	@Override
	public String formatar(EnderecoDTO dto) {
//		return "abc";
		String enderecoCompleto = "";
		
		enderecoCompleto += montarParteEndereco(dto.end());
		enderecoCompleto += montarParteEndereco(dto.bairro());
		enderecoCompleto += montarParteEndereco(dto.cidade());
		enderecoCompleto += montarParteEndereco(dto.uf());
		enderecoCompleto += montarParteEndereco(dto.cep());
		
		
		return enderecoCompleto.isEmpty() ? "" : enderecoCompleto.substring(2);
	}
	
	private String montarParteEndereco(String parte) {
		if (parte != null && !parte.isEmpty()) {
			return separador + " " + parte;
		}
		return  "";
	}

}
