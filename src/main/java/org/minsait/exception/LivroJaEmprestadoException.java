package org.minsait.exception;

public class LivroJaEmprestadoException extends RuntimeException {

    public LivroJaEmprestadoException() {
        super("Livro já está emprestado.");
    }
}
