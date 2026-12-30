package org.minsait.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.minsait.dto.LivroRequestDTO;
import org.minsait.dto.LivroResponseDTO;
import org.minsait.entity.Livro;
import org.minsait.exception.IsbnJaCadastradoException;
import org.minsait.exception.LivroJaEmprestadoException;
import org.minsait.exception.LivroNaoEmprestadoException;
import org.minsait.exception.LivroNaoEncontradoException;
import org.minsait.repository.LivroRepository;

import java.util.List;

@ApplicationScoped
public class LivroService {

    @Inject
    LivroRepository repository;

    public List<LivroResponseDTO> listar() {
        return repository.listarTodos()
                .stream()
                .map(LivroResponseDTO::fromEntity)
                .toList();
    }

    public List<LivroResponseDTO> buscarPorAutor(String autor) {
        List<Livro> livros = repository.buscarPorAutor(autor);
        if (livros.isEmpty()) {
            throw new LivroNaoEncontradoException();
        }
        return livros.stream()
                .map(LivroResponseDTO::fromEntity)
                .toList();
    }

    public LivroResponseDTO buscar(Long id) {
        return LivroResponseDTO.fromEntity(buscarEntidade(id));
    }

    @Transactional
    public LivroResponseDTO criar(LivroRequestDTO dto) {
        validarIsbnUnico(dto.isbn(), null);
        Livro livro = new Livro();
        preencher(livro, dto);
        repository.salvar(livro);
        return LivroResponseDTO.fromEntity(livro);
    }

    @Transactional
    public LivroResponseDTO atualizar(Long id, LivroRequestDTO dto) {
        Livro livro = buscarEntidade(id);
        validarIsbnUnico(dto.isbn(), id);
        // Entidade gerenciada: o Hibernate faz o UPDATE sozinho (dirty checking)
        preencher(livro, dto);
        return LivroResponseDTO.fromEntity(livro);
    }

    @Transactional
    public void remover(Long id) {
        repository.remover(buscarEntidade(id));
    }

    @Transactional
    public LivroResponseDTO emprestar(Long id) {
        Livro livro = repository.buscarPorIdComBloqueio(id)
                .orElseThrow(LivroNaoEncontradoException::new);
        if (!livro.getDisponivel()) {
            throw new LivroJaEmprestadoException();
        }
        livro.setDisponivel(false);
        return LivroResponseDTO.fromEntity(livro);
    }

    @Transactional
    public LivroResponseDTO devolver(Long id) {
        Livro livro = repository.buscarPorIdComBloqueio(id)
                .orElseThrow(LivroNaoEncontradoException::new);
        if (livro.getDisponivel()) {
            throw new LivroNaoEmprestadoException();
        }
        livro.setDisponivel(true);
        return LivroResponseDTO.fromEntity(livro);
    }

    // ---------- métodos auxiliares ----------

    private Livro buscarEntidade(Long id) {
        return repository.buscarPorId(id)
                .orElseThrow(LivroNaoEncontradoException::new);
    }

    // Na atualização, o próprio livro pode manter o seu ISBN
    private void validarIsbnUnico(String isbn, Long idAtual) {
        repository.buscarPorIsbn(isbn)
                .filter(existente -> !existente.getId().equals(idAtual))
                .ifPresent(existente -> {
                    throw new IsbnJaCadastradoException(isbn);
                });
    }

    private void preencher(Livro livro, LivroRequestDTO dto) {
        livro.setTitulo(dto.titulo());
        livro.setAutor(dto.autor());
        livro.setIsbn(dto.isbn());
        livro.setAnoPublicacao(dto.anoPublicacao());
    }
}