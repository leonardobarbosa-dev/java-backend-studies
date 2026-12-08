package com.leonardobarbosa.javastudy.junit.domain;

import lombok.NonNull;

import java.util.Objects;

    /*
        Record -> tipo especial de classe introduzido no Java 16,
        utilizado principalmente para representar dados.

        - Declara os atributos diretamente nos parâmetros do record.
        - Gera automaticamente o construtor, os métodos de acesso,
          equals(), hashCode() e toString().
        - Os componentes são final, não podendo ter seus valores
          reassociados após a criação do objeto.
        - Não exige getters tradicionais: o acesso é feito pelo nome
          do componente, como user.name().
        - É útil para DTOs que apenas agrupam e transportam dados.
        -  Exemplo no pacote: src.main.java.com.leonardobarbosa.javastudy.patterns.dto
     */

public record PersonRecord(String name, int age) {

    // Construtores compactos permitem validar dados recebidos pela record
    public PersonRecord {
        Objects.requireNonNull(name);   // Lança NullPointerException se nome for null
        if (age <= 0) throw new IllegalArgumentException("Age don't be negative");
    }
}
