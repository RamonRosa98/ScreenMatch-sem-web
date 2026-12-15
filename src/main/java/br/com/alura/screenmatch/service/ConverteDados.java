package br.com.alura.screenmatch.service;

import tools.jackson.databind.ObjectMapper;

//ObjectMapper - objeto do Jackson que faz a conversão de JSON para objeto Java e vice-versa
public class ConverteDados implements IConverteDados {
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T obterDados(String json, Class<T> classe) {
        return mapper.readValue(json, classe);
    }
}

