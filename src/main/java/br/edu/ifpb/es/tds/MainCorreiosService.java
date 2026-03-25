package br.edu.ifpb.es.tds;

import br.edu.ifpb.es.tds.services.impl.AtendeClienteImpl;
import br.edu.ifpb.es.tds.services.impl.CorreiosServiceImpl;
import br.edu.ifpb.es.tds.services.FormatadorEndereco;
import br.edu.ifpb.es.tds.services.impl.FormatadorEnderecoConcatenado;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClient;

public class MainCorreiosService {

	public static void main(String[] args) throws Exception {

		RestClient restClient = RestClient.builder()
				.baseUrl("https://brasilapi.com.br/api/cep/v1")
				.messageConverters(converters -> converters.add(new MappingJackson2HttpMessageConverter()))
				.build();
		AtendeClienteImpl atendeCliente = new AtendeClienteImpl(restClient);
		FormatadorEndereco formatadorEndereco = new FormatadorEnderecoConcatenado(",");
		CorreiosServiceImpl correiosService = new CorreiosServiceImpl(atendeCliente, formatadorEndereco);

		// Monteiro-PB
		System.out.println(correiosService.recuperarEnderecoCompletoFormatado("58500000"));
		System.out.println(correiosService.recuperarEnderecoCompletoFormatado("58500970"));
		System.out.println(correiosService.recuperarEnderecoCompletoFormatado("58500974"));
		System.out.println(correiosService.recuperarEnderecoCompletoFormatado("58500975"));
		System.out.println(correiosService.recuperarEnderecoCompletoFormatado("58500976"));

		// Esperança-PB
		System.out.println(correiosService.recuperarEnderecoCompletoFormatado("58135000"));
		System.out.println(correiosService.recuperarEnderecoCompletoFormatado("58135970"));
		System.out.println(correiosService.recuperarEnderecoCompletoFormatado("58135971"));

		// Inválido:
		//System.out.println(correiosService.recuperarEnderecoCompletoFormatado("5850097a"));
	}
	
}
