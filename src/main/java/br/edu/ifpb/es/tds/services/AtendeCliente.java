package br.edu.ifpb.es.tds.services;

import br.edu.ifpb.es.tds.model.EnderecoDTO;

public interface AtendeCliente {

    EnderecoDTO consultaCEP(String cep) throws IllegalArgumentException;
}
