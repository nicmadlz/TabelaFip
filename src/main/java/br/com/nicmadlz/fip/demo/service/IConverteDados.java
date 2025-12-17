package br.com.nicmadlz.fip.demo.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
