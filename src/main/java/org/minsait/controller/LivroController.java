package org.minsait.controller;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.minsait.dto.LivroRequestDTO;
import org.minsait.dto.LivroResponseDTO;
import org.minsait.service.LivroService;

import java.net.URI;
import java.util.List;

@Path("/livros")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LivroController {

    @Inject
    LivroService service;

    @GET
    public List<LivroResponseDTO> listar(@QueryParam("autor") String autor) {
        return (autor == null || autor.isBlank())
                ? service.listar()
                : service.buscarPorAutor(autor);
    }

    @GET
    @Path("/{id}")
    public LivroResponseDTO buscar(@PathParam("id") Long id) {
        return service.buscar(id);
    }

    @POST
    public Response criar(@Valid LivroRequestDTO dto) {
        LivroResponseDTO criado = service.criar(dto);
        return Response.created(URI.create("/livros/" + criado.id()))
                .entity(criado)
                .build();
    }

    @PUT
    @Path("/{id}")
    public LivroResponseDTO atualizar(@PathParam("id") Long id,
                                        @Valid LivroRequestDTO dto) {
        return service.atualizar(id, dto);
    }

    @POST
    @Path("/{id}/emprestar")
    public LivroResponseDTO emprestar(@PathParam("id") Long id) {
        return service.emprestar(id);
    }

    @POST
    @Path("/{id}/devolver")
    public LivroResponseDTO devolver(@PathParam("id") Long id) {
        return service.devolver(id);
    }

    @DELETE
    @Path("/{id}")
    public Response remover(@PathParam("id") Long id) {
        service.remover(id);
        return Response.noContent().build();
    }
}