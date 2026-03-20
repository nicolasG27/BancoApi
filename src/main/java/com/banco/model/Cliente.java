package com.banco.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Cliente {//es una clase pero de puros getters y que ya tiene el construtor definido
    private Long id;
    private String nombre;
    private String apellido;
    private String email;

}
