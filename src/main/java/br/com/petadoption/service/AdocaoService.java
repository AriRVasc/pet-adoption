package br.com.petadoption.service;

import br.com.petadoption.entity.Adocao;
import br.com.petadoption.entity.Pet;
import br.com.petadoption.entity.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import br.com.petadoption.enums.StatusAdocao;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class AdocaoService {

    @Transactional
    public Adocao adotar(Long usuarioId, Long petId) {

        Usuario usuario = Usuario.findById(usuarioId);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }

        Pet pet = Pet.findById(petId);
        if (pet == null) {
            throw new IllegalArgumentException("Pet não encontrado");
        }

        if (Adocao.find("pet.id", petId).firstResult() != null) {
            throw new IllegalStateException("Pet já possui uma adoção");
        }

        Adocao adocao = new Adocao();
        adocao.usuario = usuario;
        adocao.pet = pet;
        adocao.status = StatusAdocao.SOLICITADA;
        adocao.dataAdocao = LocalDate.now().atStartOfDay();
        adocao.persist();

        return adocao;
    }

    @Transactional
    public void aprovar(Long adocaoId) {
        Adocao adocao = Adocao.findById(adocaoId);

        if (adocao == null) {
            throw new IllegalArgumentException("Adoção não encontrada");
        }

        if (adocao.status != StatusAdocao.SOLICITADA) {
            throw new IllegalStateException("Adoção não pode ser aprovada");
        }

        adocao.status = StatusAdocao.APROVADA;
    }

    @Transactional
    public void cancelar(Long adocaoId) {
        Adocao adocao = Adocao.findById(adocaoId);

        if (adocao == null) {
            throw new IllegalArgumentException("Adoção não encontrada");
        }

        if (adocao.status == StatusAdocao.APROVADA) {
            throw new IllegalStateException("Adoção aprovada não pode ser cancelada");
        }

        adocao.status = StatusAdocao.CANCELADA;
    }

    public List<Adocao> listar() {
        return Adocao.listAll();
    }
}
