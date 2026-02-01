package br.com.petadoption.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Pet extends PanacheEntity {

    public String nome;
    public String idade;
    public String raca;
}
