package com.grupo6.api.domain;

import lombok.*;
import org.springframework.beans.factory.ListableBeanFactory;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Lutador {
    private long id;
    private String nome;
    private Elemento elemento;
    Map<String, Integer> habilidades = new HashMap<>();
    private List<String> ordemDeCombate = new ArrayList<>();

}