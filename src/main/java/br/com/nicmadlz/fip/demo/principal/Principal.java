package br.com.nicmadlz.fip.demo.principal;

import br.com.nicmadlz.fip.demo.model.*;
import br.com.nicmadlz.fip.demo.service.ConsumoAPI;
import br.com.nicmadlz.fip.demo.service.ConverteDados;

import java.util.Scanner;

public class Principal {

    public void exibeMenu() {
        Scanner in = new Scanner(System.in);
        ConsumoAPI consumo = new ConsumoAPI();
        ConverteDados conversor = new ConverteDados();
        var json = "";
        String veiculo = "";

        final String endereco = "https://parallelum.com.br/fipe/api/v1/";

        System.out.println("Digite o número do que você quer ver: ");
        System.out.println("1- Carros");
        System.out.println("2- Motos");
        System.out.println("3- Caminhões");
        int opcao = in.nextInt();

        switch (opcao) {
            case 1:
                veiculo = endereco + "carros/marcas";
                json = consumo.obterDados(veiculo);
                break;
            case 2:
                veiculo = endereco + "motos/marcas";
                json = consumo.obterDados(veiculo);
                break;
            case 3:
                veiculo = endereco + "caminhoes/marcas";
                json = consumo.obterDados(veiculo);
        }

        DadosVeiculo[] marcas = conversor.obterDados(json, DadosVeiculo[].class);

        for (DadosVeiculo m : marcas) {
            System.out.println(m.codigo() + " - " + m.marca());
        }

        System.out.println("Digite o código da marca desejada: ");
        String num = in.next();
        String mod = veiculo + "/" + num + "/modelos/";

        json = consumo.obterDados(mod);

        ListaModelos lista = conversor.obterDados(json, ListaModelos.class);

        for (DadosModelo m : lista.modelos()) {
            System.out.println(m.codigo() + " - " + m.modelo());
        }

        System.out.println("Digite o código do modelo: ");
        String num2 = in.next();

        String urlAno = mod + num2 + "/anos/";
        json = consumo.obterDados(urlAno);

        DadosAno[] anos = conversor.obterDados(json, DadosAno[].class);

        System.out.println("Tabela FIP por anos: ");
        for (DadosAno a : anos) {
            String urlFipe = urlAno + a.codigo();

            json = consumo.obterDados(urlFipe);
            DadosFIP fip = conversor.obterDados(json, DadosFIP.class);

            System.out.println("[Marca: " + fip.Marca()+"\nModelo: "+fip.Modelo() + "\nMês Referencia: " + fip.MesReferencia() +
                    "\nValor: " + fip.Valor()+ "\nAno: " + fip.AnoModelo() + "] \n" + "\n");

        }
    }
}