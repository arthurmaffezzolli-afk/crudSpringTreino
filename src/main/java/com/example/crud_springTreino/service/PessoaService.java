package com.example.crud_springTreino.service;


// ============================================================
// CAMADA SERVICE (Serviço / Regras de Negócio)
// ============================================================
// O Service contém a lógica de negócio da aplicação.
// Ele fica entre o Controller (que recebe as requisições HTTP)
// e o Repository (que acessa o banco de dados).
// Essa separação facilita manutenção, testes e reutilização.
// ============================================================

import com.example.crud_springTreino.model.Pessoa;
import com.example.crud_springTreino.repository.PessoaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service registra esta classe como um componente de serviço no
// contexto do Spring. Isso permite que ela seja injetada em outras
// classes automaticamente via @Autowired ou injeção por construtor.
@Service

// @RequiredArgsConstructor é do Lombok. Gera um construtor com todos
// os campos "final", permitindo que o Spring injete as dependências
// automaticamente (injeção por construtor — boa prática recomendada).
@RequiredArgsConstructor
public class PessoaService {

    // O repository é injetado pelo Spring (inversão de controle / IoC).
    // O "final" garante que ele não seja alterado após a injeção.
    private final PessoaRepository repository;

    // -------------------------------------------------------
    // READ — Listar todas as pessoas
    // -------------------------------------------------------
    // Chama o método findAll() do JPA, que executa:
    // SELECT * FROM pessoas
    // Retorna uma lista com todos os registros da tabela.
    public List<Pessoa> listar() {
        return repository.findAll();
    }

    // -------------------------------------------------------
    // READ — Buscar uma pessoa pelo ID
    // -------------------------------------------------------
    // findById(id) retorna um Optional<Pessoa>, ou seja, pode ou não
    // conter um valor (evita NullPointerException).
    // orElseThrow() lança uma exceção se o ID não for encontrado,
    // informando ao Controller que o recurso não existe.
    public Pessoa buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada."));
    }

    // -------------------------------------------------------
    // CREATE — Salvar uma nova pessoa
    // -------------------------------------------------------
    // repository.save() verifica o ID:
    //   - Se o ID for null → executa um INSERT (cria novo registro).
    //   - Se o ID já existir → executa um UPDATE (atualiza o registro).
    // Retorna o objeto salvo, já com o ID gerado pelo banco.
    public Pessoa salvar(Pessoa pessoa) {
        return repository.save(pessoa);
    }

    // -------------------------------------------------------
    // UPDATE — Atualizar os dados de uma pessoa existente
    // -------------------------------------------------------
    // 1. Busca a pessoa pelo ID (lança exceção se não existir).
    // 2. Atualiza os campos com os novos dados recebidos.
    // 3. Salva o objeto atualizado no banco (executa UPDATE).
    // Retorna a pessoa com os dados atualizados.
    public Pessoa atualizar(Long id, Pessoa dados) {
        Pessoa pessoa = buscarPorId(id);        // busca o registro existente
        pessoa.setNome(dados.getNome());        // substitui o nome
        pessoa.setIdade(dados.getIdade());      // substitui a idade
        return repository.save(pessoa);         // salva as alterações
    }

    // -------------------------------------------------------
    // DELETE — Excluir uma pessoa pelo ID
    // -------------------------------------------------------
    // deleteById(id) executa: DELETE FROM pessoas WHERE id = ?
    // O método não retorna nada (void), apenas remove o registro.
    public void excluir(Long id) {
        repository.deleteById(id);
    }

}
