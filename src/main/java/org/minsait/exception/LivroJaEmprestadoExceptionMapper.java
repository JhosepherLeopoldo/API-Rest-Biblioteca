package org.minsait.exception;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class LivroJaEmprestadoExceptionMapper implements ExceptionMapper<LivroJaEmprestadoException> {

    public record Erro(String title, int status, String message) {}

    @Override
    public Response toResponse(LivroJaEmprestadoException e) {
        int status = Response.Status.CONFLICT.getStatusCode();
        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(new Erro("Conflict", status, e.getMessage()))
                .build();
    }
}
