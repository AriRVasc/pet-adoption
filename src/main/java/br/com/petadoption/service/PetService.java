package br.com.petadoption.service;

import br.com.petadoption.entity.Pet;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class PetService {

    public List<Pet> findAll(){
        return Pet.findAll().list();

    }

    public Pet findById(Long id){
        return Pet.findById(id);
    }

    public Pet cadastrar(Pet pet){
        pet.persist();
        return pet;
    }

    public void remover(Long id){
        Pet pet = Pet.findById(id);
        if (pet == null) {
            throw new IllegalArgumentException("Pet não encontrado");
        }
        pet.delete();
    }
}
