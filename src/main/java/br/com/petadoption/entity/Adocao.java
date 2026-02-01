package br.com.petadoption.entity;

import br.com.petadoption.enums.StatusAdocao;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Adocao extends PanacheEntity {

    @ManyToOne(optional = false) // Uma adoção NÃO pode existir sem um usuário
    @JoinColumn(name = "usuario_id", nullable = false)
    public Usuario usuario;

    @OneToOne(optional = false)
    @JoinColumn(name = "pet_id")
    public Pet pet;

    @Column(name = "data_adocao", nullable = false)
    public LocalDateTime dataAdocao;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_adocao", nullable = false)
    public StatusAdocao status;




}
