package com.example.crud_springTreino.controller;


// ============================================================
// CAMADA CONTROLLER (Controlador / Ponto de Entrada da API)
// ============================================================
// O Controller recebe as requisições HTTP do cliente (browser,
// Postman, aplicativo front-end, etc.) e retorna as respostas.
// Ele NÃO contém regras de negócio — apenas delega ao Service.
// No padrão REST, cada endpoint representa uma operação CRUD.
// ============================================================

import com.example.crud_springTreino.model.Pessoa;
import com.example.crud_springTreino.service.PessoaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController combina @Controller + @ResponseBody.
// Indica que esta classe é um controlador REST e que todos os
// métodos retornam dados (JSON) diretamente no corpo da resposta HTTP.
@RestController

// @RequestMapping define a URL base para todos os endpoints desta classe.
// Todos os métodos aqui responderão a caminhos que começam com /pessoas.
@RequestMapping("/pessoas")

// @RequiredArgsConstructor (Lombok) gera construtor com o campo "final",
// permitindo a injeção automática do PessoaService pelo Spring.
@RequiredArgsConstructor
public class PessoaController {

    // O Service é injetado automaticamente pelo Spring (IoC).
    // O Controller usa o Service para executar as operações.
    private final PessoaService service;

    // -------------------------------------------------------
    // GET /pessoas — Listar todas as pessoas
    // -------------------------------------------------------
    // @GetMapping mapeia requisições HTTP GET para este método.
    // Retorna a lista de pessoas em formato JSON automaticamente.
    // Exemplo de chamada: GET http://localhost:8080/pessoas
    @GetMapping
    public List<Pessoa> listar() {
        return service.listar();
    }

    // -------------------------------------------------------
    // GET /pessoas/{id} — Buscar uma pessoa pelo ID
    // -------------------------------------------------------
    // @GetMapping("/{id}") mapeia GET com um parâmetro na URL.
    // @PathVariable extrai o valor {id} da URL e passa ao método.
    // ResponseEntity permite controlar o status HTTP da resposta.
    // ResponseEntity.ok() retorna HTTP 200 (OK) com o objeto no corpo.
    // Exemplo: GET http://localhost:8080/pessoas/1
    @GetMapping("/{id}")
    public ResponseEntity<Pessoa> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // -------------------------------------------------------
    // POST /pessoas — Cadastrar uma nova pessoa
    // -------------------------------------------------------
    // @PostMapping mapeia requisições HTTP POST para este método.
    // @RequestBody lê o JSON do corpo da requisição e converte
    // automaticamente para um objeto do tipo Pessoa.
    // Retorna HTTP 200 (OK) com a pessoa salva (incluindo o ID gerado).
    // Exemplo: POST http://localhost:8080/pessoas
    //   Body: { "nome": "Ana", "idade": 25 }
    @PostMapping
    public ResponseEntity<Pessoa> salvar(@RequestBody Pessoa pessoa) {
        return ResponseEntity.ok(service.salvar(pessoa));
    }

    // -------------------------------------------------------
    // PUT /pessoas/{id} — Atualizar os dados de uma pessoa
    // -------------------------------------------------------
    // @PutMapping mapeia requisições HTTP PUT para este método.
    // Recebe o ID pela URL (@PathVariable) e os novos dados
    // pelo corpo da requisição (@RequestBody).
    // Retorna HTTP 200 (OK) com os dados atualizados.
    // Exemplo: PUT http://localhost:8080/pessoas/1
    //   Body: { "nome": "Ana Silva", "idade": 26 }
    @PutMapping("/{id}")
    public ResponseEntity<Pessoa> atualizar(
            @PathVariable Long id,
            @RequestBody Pessoa dados) {
        return ResponseEntity.ok(service.atualizar(id, dados));
    }

    // -------------------------------------------------------
    // DELETE /pessoas/{id} — Excluir uma pessoa pelo ID
    // -------------------------------------------------------
    // @DeleteMapping mapeia requisições HTTP DELETE para este método.
    // Após excluir, retorna HTTP 204 (No Content) — resposta de sucesso
    // sem corpo, pois não há dados a retornar após a exclusão.
    // Exemplo: DELETE http://localhost:8080/pessoas/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build(); // HTTP 204
    }

}