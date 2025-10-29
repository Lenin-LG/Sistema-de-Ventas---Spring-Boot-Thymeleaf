package com.cibertec.app.entity;

import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;

@Entity
@Getter
@Setter
@Table(name = "asesor_vta")
public class Asesor {

    @Id
    private int codasesor;

    private String nombres;

    private String email;

    private String telefono;

}
