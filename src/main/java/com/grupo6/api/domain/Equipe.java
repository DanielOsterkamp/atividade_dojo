package com.grupo6.api.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class Equipe {
    String nome;
    String teamKey;
    private Long id;
    private ArrayList<Lutador> lutadores;

}
