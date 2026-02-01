package br.com.petadoption.resource;

import br.com.petadoption.dto.request.PetRequestDTO;
import br.com.petadoption.dto.response.PetResponseDTO;
import br.com.petadoption.entity.Pet;
import br.com.petadoption.mapper.PetMapper;
import br.com.petadoption.service.PetService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;


@ApplicationScoped
@Path("/pet")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PetResource {

    @Inject
    PetService petService;

    @Inject
    PetMapper petMapper;

    @GET
    public List<PetResponseDTO> findAll() {
        return petService.findAll()
                .stream()
                .map(petMapper::toResponse)
                .toList();
    }

    @POST
    @Transactional
    public Response cadatrar(PetRequestDTO petDto) {
        Pet pet = petMapper.toEntity((petDto));
        petService.cadastrar(pet);

        return Response.status(Response.Status.CREATED)
                .entity(petMapper.toResponse(pet))
                .build();
    }

    @GET
    @Path("/{id}")
    public Response findById(
            @PathParam("id") Long id) {
        Pet pet = petService.findById(id);
        return Response.ok(petMapper.toResponse(pet)).build();

    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response remover(@PathParam("id") Long id) {
        petService.remover(id);
        return Response.noContent().build();
    }

}