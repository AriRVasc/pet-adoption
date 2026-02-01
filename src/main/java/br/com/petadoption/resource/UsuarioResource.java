package br.com.petadoption.resource;

import br.com.petadoption.dto.request.UsuarioRequestDTO;
import br.com.petadoption.dto.response.UsuarioResponseDTO;
import br.com.petadoption.entity.Usuario;
import br.com.petadoption.mapper.UsuarioMapper;
import br.com.petadoption.service.UsuarioService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@ApplicationScoped
@Path("/usuario")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public final class UsuarioResource {

    @Inject
    UsuarioService usuarioService;

    @Inject
    UsuarioMapper mapper;

    @GET
    public List<UsuarioResponseDTO> findAll() {
        return usuarioService.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();


    }

    @POST
    @Transactional
    public Response cadastrar(@Valid UsuarioRequestDTO dto) {
        Usuario usuario = mapper.toEntity(dto);
        usuarioService.cadastrar(usuario);

        return Response.status(Response.Status.CREATED)
                .entity(mapper.toResponse(usuario))
                .build();
    }

    @GET
    @Path("/{id}")
    public Response findById(
            @PathParam("id") Long id) {
        Usuario usuario = usuarioService.findById(id);
        return Response.ok(mapper.toResponse(usuario)).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response remover(@PathParam("id") Long id) {
        usuarioService.remover(id);
        return Response.noContent().build();
    }

}

