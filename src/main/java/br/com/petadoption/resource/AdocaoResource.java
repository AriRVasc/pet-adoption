package br.com.petadoption.resource;


import br.com.petadoption.dto.request.AdocaoRequestDTO;
import br.com.petadoption.dto.response.AdocaoResponseDTO;
import br.com.petadoption.entity.Adocao;
import br.com.petadoption.mapper.AdocaoMapper;
import br.com.petadoption.service.AdocaoService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/adocoes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class AdocaoResource {

    @Inject
    AdocaoService adocaoService;

    @Inject
    AdocaoMapper adocaoMapper;

    @POST
    @Transactional
    public Response adotar(AdocaoRequestDTO dto) {
        Adocao adocao = adocaoService.adotar(dto.usuarioId, dto.petId);

        return Response.status(Response.Status.CREATED)
                .entity(adocaoMapper.toResponse(adocao))
                .build();
    }

    @PUT
    @Path("/{id}/aprovar")
    @Transactional
    public Response aprovar(@PathParam("id") Long id) {
        adocaoService.aprovar(id);
        return Response.noContent().build();
    }

    @PUT
    @Path("/{id}/cancelar")
    @Transactional
    public Response cancelar(@PathParam("id") Long id) {
        adocaoService.cancelar(id);
        return Response.noContent().build();
    }


    @GET
    public List<AdocaoResponseDTO> listar() {
        return adocaoService.listar()
                .stream()
                .map(adocaoMapper::toResponse)
                .toList();
    }

}
