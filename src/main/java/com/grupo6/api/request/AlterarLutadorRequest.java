package com.grupo6.api.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.grupo6.api.domain.Elemento;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@JsonIgnoreProperties("id")
public class AlterarLutadorRequest {
    private String nome;
    private Elemento elemento;
    private Map<String, Integer> habilidades = new HashMap<>();
    private List<String> ordemCombate = new ArrayList<>();
}
