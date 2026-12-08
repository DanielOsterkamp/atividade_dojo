package com.grupo6.api.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class Equipe {

    private Long id;
    private ArrayList<Lutador> lutadores;

}
