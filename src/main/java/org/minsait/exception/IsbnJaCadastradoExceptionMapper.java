package org.minsait.exception;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.List;

@Provider
public class IsbnJaCadastradoExceptionMapper implements ExceptionMapper<IsbnJaCadastradoException> {

    // Mesmo formato do erro 400 das validações
    public record Erro(String title, int status, List<Violacao> violations) {}

    public record Violacao(String field, String message) {}

    @Override
    public Response toResponse(IsbnJaCadastradoException e) {
        int status = Response.Status.CONFLICT.getStatusCode();
        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(new Erro("Conflict", status, List.of(new Violacao("isbn", e.getMessage()))))
                .build();
    }
}
