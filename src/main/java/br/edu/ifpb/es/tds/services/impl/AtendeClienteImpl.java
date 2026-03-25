package br.edu.ifpb.es.tds.services.impl;

import br.edu.ifpb.es.tds.model.EnderecoDTO;
import br.edu.ifpb.es.tds.services.AtendeCliente;
import org.springframework.http.MediaType;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

public class AtendeClienteImpl implements AtendeCliente {

    private final RestClient restClient;

    public AtendeClienteImpl(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public EnderecoDTO consultaCEP(String cep) {
        try {
            EnderecoRest consultaCEP = restClient.get()
                    .uri("/{cep}", cep)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .body(EnderecoRest.class);
            return traduzirRetornoRest(consultaCEP);
        } catch (HttpClientErrorException.BadRequest e) {
            throw new IllegalArgumentException(String.format("CEP inválido: %s", cep));
        }
    }

    private EnderecoDTO traduzirRetornoRest(EnderecoRest enderecoRest) {
        EnderecoDTO dto = new EnderecoDTO(enderecoRest.neighborhood(), enderecoRest.cep(), enderecoRest.city(), enderecoRest.street(), enderecoRest.state());
        return dto;
    }

    private record EnderecoRest(String cep, String state, String city, String neighborhood, String street, String service) {
    }
}
