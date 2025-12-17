package br.com.nicmadlz.fip.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ListaModelos(List<DadosModelo> modelos) {}

