package br.com.nicmadlz.fip.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosFIP(String Valor,
                       String Marca,
                       String Modelo,
                       String MesReferencia,
                       String AnoModelo) {
}
