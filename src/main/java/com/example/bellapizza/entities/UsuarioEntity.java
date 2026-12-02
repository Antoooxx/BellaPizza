package com.example.bellapizza.entities;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class UsuarioEntity {

    private int id;
    private String nombre;
    private String usuario;
    private String email;
    private String contrasenha;
    private String tipo;
    private boolean activo;

}
