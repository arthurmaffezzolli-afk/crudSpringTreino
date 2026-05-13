package com.example.crud_springTreino.repository;
// ============================================================
// CAMADA REPOSITORY (Repositório / Acesso a Dados)
// ============================================================
// O Repository é responsável pela comunicação com o banco de dados.
// Ele substitui o que antes era feito manualmente com JDBC
// (Connection, PreparedStatement, ResultSet, etc.).
// O Spring Data JPA gera a implementação automaticamente em tempo
// de execução — não precisamos escrever nenhuma query SQL básica!
// ============================================================

import com.example.crud_springTreino.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<Pessoa, Long> recebe dois tipos genéricos:
//   - Pessoa: é a entidade que este repositório gerencia.
//   - Long:   é o tipo do campo @Id (chave primária) da entidade.
//
// Ao estender JpaRepository, ganhamos gratuitamente os métodos:
//   - findAll()          → SELECT * FROM pessoas
//   - findById(id)       → SELECT * FROM pessoas WHERE id = ?
//   - save(pessoa)       → INSERT ou UPDATE (se o id já existir)
//   - deleteById(id)     → DELETE FROM pessoas WHERE id = ?
//   - count()            → SELECT COUNT(*) FROM pessoas
//   - existsById(id)     → verifica se um registro existe pelo id
//   ... e muitos outros!
//
// Como é uma interface, não há necessidade de usar @Repository aqui,
// pois o Spring já a detecta e registra automaticamente no contexto.
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {


}