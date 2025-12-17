package br.com.nicmadlz.fip.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosAno(String codigo,
                       String nome) {
}
