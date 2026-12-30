package org.minsait.exception;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class LivroNaoEncontradoExceptionMapper implements ExceptionMapper<LivroNaoEncontradoException> {

    public record Erro(String title, int status, String message) {}

    @Override
    public Response toResponse(LivroNaoEncontradoException e) {
        int status = Response.Status.NOT_FOUND.getStatusCode();
        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(new Erro("Not Found", status, e.getMessage()))
                .build();
    }
}
