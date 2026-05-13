package com.example.crud_springTreino.model;



// ============================================================
// CAMADA MODEL (Entidade / Modelo de Dados)
// ============================================================
// A classe Model representa uma tabela do banco de dados.
// Cada objeto desta classe equivale a uma linha dessa tabela.
// No padrão MVC do Spring, o Model é o "M".
// ============================================================

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Entity informa ao JPA (Java Persistence API) que esta classe
// é uma entidade gerenciada, ou seja, ela será mapeada para uma
// tabela no banco de dados automaticamente.
@Entity

// @Table define o nome da tabela no banco. Se omitido, o JPA usaria
// o próprio nome da classe como nome da tabela.
@Table(name = "pessoas")

// @Data é do Lombok. Gera automaticamente: getters, setters,
// toString(), equals() e hashCode() — eliminando código repetitivo.
@Data

// @NoArgsConstructor gera um construtor sem parâmetros.
// O JPA exige que toda entidade tenha um construtor vazio.
@NoArgsConstructor

// @AllArgsConstructor gera um construtor com todos os campos
// como parâmetros, útil para criar objetos de forma rápida.
@AllArgsConstructor
public class Pessoa {

    // @Id marca este campo como a chave primária da tabela.
    @Id

    // @GeneratedValue indica que o valor do ID será gerado automaticamente.
    // GenerationType.IDENTITY delega a geração ao banco de dados
    // (equivale ao AUTO_INCREMENT no MySQL, por exemplo).
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campo mapeado para a coluna "nome" na tabela "pessoas".
    private String nome;

    // Campo mapeado para a coluna "idade" na tabela "pessoas".
    private Integer idade;

}
