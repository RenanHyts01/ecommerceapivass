package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)

public class Usuario {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;
    private String nomeCompleto;
    private String email;
    private String senha;
    private Date dataUpdate;
    private Date dataCadastrado;
    private String fotoUrl;



}
