package org.minsait.exception;

public class IsbnJaCadastradoException extends RuntimeException {

    public IsbnJaCadastradoException(String isbn) {
        super("Já existe um livro com o código de edição " + isbn);
    }
}
