package com.example.PesqFipe.principal;

import com.example.PesqFipe.model.DadosMarca;
import com.example.PesqFipe.model.DadosModelo;
import com.example.PesqFipe.model.DadosVeiculo;
import com.example.PesqFipe.model.Modelos;
import com.example.PesqFipe.service.ConsumoApi;
import com.example.PesqFipe.service.ConverteDados;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private final Scanner leitura = new Scanner(System.in);
    private final ConsumoApi consumo = new ConsumoApi();
    private final ConverteDados conversor = new ConverteDados();
    private final String URL_BASE = "https://parallelum.com.br/fipe/api/v1/";

    public void exibeMenu() {
        System.out.println("**** OPÇÕES ****");
        System.out.println("Carro");
        System.out.println("Moto");
        System.out.println("Caminhão");
        System.out.print("Digite uma das opções para consulta: ");
        var opcao = leitura.nextLine();

        String endereco;
        if (opcao.toLowerCase().contains("carr")) {
            endereco = URL_BASE + "carros/marcas";
        } else if (opcao.toLowerCase().contains("mot")) {
            endereco = URL_BASE + "motos/marcas";
        } else {
            endereco = URL_BASE + "caminhoes/marcas";
        }

        var json = consumo.obterDados(endereco);
        var marcas = conversor.obterLista(json, DadosMarca.class);
        marcas.stream()
                .sorted(Comparator.comparing(DadosMarca::codigo))
                .forEach(m -> System.out.println("Cód: " + m.codigo() + " | Marca: " + m.nome()));

        System.out.print("\nDigite o código da marca para consulta: ");
        var codigoMarca = leitura.nextLine();

        endereco = endereco + "/" + codigoMarca + "/modelos";
        json = consumo.obterDados(endereco);
        var modeloLista = conversor.obterDados(json, Modelos.class);

        System.out.println("\nModelos dessa marca:");
        modeloLista.modelos().stream()
                .sorted(Comparator.comparing(DadosModelo::codigo))
                .forEach(m -> System.out.println("Cód: " + m.codigo() + " | Modelo: " + m.nome()));

        System.out.print("\nDigite um trecho do nome do veículo para filtrar: ");
        var nomeVeiculo = leitura.nextLine();

        List<DadosModelo> modelosFiltrados = modeloLista.modelos().stream()
                .filter(m -> m.nome().toLowerCase().contains(nomeVeiculo.toLowerCase()))
                .collect(Collectors.toList());

        System.out.println("\nModelos filtrados:");
        modelosFiltrados.forEach(m -> System.out.println("Cód: " + m.codigo() + " | Modelo: " + m.nome()));

        System.out.print("\nDigite o código do modelo para buscar os valores: ");
        var codigoModelo = leitura.nextLine();

        endereco = endereco + "/" + codigoModelo + "/anos";
        json = consumo.obterDados(endereco);
        List<DadosModelo> anos = conversor.obterLista(json, DadosModelo.class);

        System.out.println("\nValores para o modelo escolhido por ano:");
        for (DadosModelo ano : anos) {
            String enderecoAnos = endereco + "/" + ano.codigo();
            json = consumo.obterDados(enderecoAnos);
            DadosVeiculo veiculo = conversor.obterDados(json, DadosVeiculo.class);
            System.out.printf("Ano: %s | Valor: %s\n", veiculo.ano(), veiculo.valor());
        }
    }
}