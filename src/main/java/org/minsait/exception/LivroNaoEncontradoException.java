package org.minsait.exception;

public class LivroNaoEncontradoException extends RuntimeException {

    public LivroNaoEncontradoException() {
        super("Livro não encontrado.");
    }
}
