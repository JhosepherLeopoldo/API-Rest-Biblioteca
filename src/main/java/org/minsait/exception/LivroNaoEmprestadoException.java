package org.minsait.exception;

public class LivroNaoEmprestadoException extends RuntimeException {

    public LivroNaoEmprestadoException() {
        super("Livro não está emprestado.");
    }
}
