package com.grupo6.api.Response;


import com.grupo6.api.domain.Lutador;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListarLutadoresResponse {

    private ArrayList<Lutador> lutadores;

}
