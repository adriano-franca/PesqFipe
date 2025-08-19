package com.example.PesqFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DadosMarca(@JsonAlias("codigo") String codigo,
                         @JsonAlias("nome") String nome) {
}