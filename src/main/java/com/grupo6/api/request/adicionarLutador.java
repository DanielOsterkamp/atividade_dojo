package com.grupo6.api.request;

import lombok.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class adicionarLutador {

    private String nome;
    private String elemento;
    Map<String, Integer> habilidades = new HashMap<>();
    private List<String> ordemDeCombate = new ArrayList<>();
}
