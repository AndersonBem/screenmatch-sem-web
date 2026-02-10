package br.com.alura.Screenmatch.service;

public interface IConverteDados {
    <T> T obterDados(String jason, Class<T> classe);
}
