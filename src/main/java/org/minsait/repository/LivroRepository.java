package org.minsait.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import org.minsait.entity.Livro;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class LivroRepository {

    @Inject
    EntityManager em;

    public List<Livro> listarTodos() {
        return em.createQuery("SELECT p FROM Livro p ORDER BY p.id", Livro.class)
                .getResultList();
    }

    public List<Livro> buscarPorAutor(String autor) {
        return em.createQuery(
                        "SELECT p FROM Livro p WHERE LOWER(p.autor) LIKE LOWER(:autor) ORDER BY p.id",
                        Livro.class)
                .setParameter("autor", "%" + autor + "%")
                .getResultList();
    }

    public Optional<Livro> buscarPorId(Long id) {
        return Optional.ofNullable(em.find(Livro.class, id));
    }

    // Bloqueia o registro até o fim da transação, evitando empréstimos ou devoluções simultâneos
    public Optional<Livro> buscarPorIdComBloqueio(Long id) {
        return Optional.ofNullable(em.find(Livro.class, id, LockModeType.PESSIMISTIC_WRITE));
    }

    public Optional<Livro> buscarPorIsbn(String isbn) {
        return em.createQuery("SELECT p FROM Livro p WHERE p.isbn = :isbn", Livro.class)
                .setParameter("isbn", isbn)
                .setMaxResults(1)
                .getResultStream()
                .findFirst();
    }

    @Transactional
    public void salvar(Livro livro) {
        em.persist(livro);
    }

    public void remover(Livro livro) {
        em.remove(livro);
    }
}