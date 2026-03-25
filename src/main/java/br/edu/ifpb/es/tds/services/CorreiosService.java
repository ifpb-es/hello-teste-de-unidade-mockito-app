package br.edu.ifpb.es.tds.services;

import br.edu.ifpb.es.tds.TecnicasDeTesteException;

import java.util.List;

public interface CorreiosService {
    List<String> recuperarEnderecosCompletosFormatados(String... ceps) throws TecnicasDeTesteException;

    String recuperarEnderecoCompletoFormatado(String cep) throws TecnicasDeTesteException;
}
