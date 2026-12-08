package com.grupo6.api.Service;

import com.grupo6.api.Response.AdicionarLutadorResponse;
import com.grupo6.api.Response.BuscarLutadorPorId;
import com.grupo6.api.Response.ListarLutadoresResponse;
import com.grupo6.api.domain.Lutador;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LutadorService {
    ArrayList<Lutador> lutadores = new ArrayList<>();

    public AdicionarLutadorResponse adiconar(Lutador lutador) {

        lutador.setId(lutadores.size());

        lutadores.add(lutador);
        return AdicionarLutadorResponse.builder()
                .id(lutador.getId()).build();
    }

    public ListarLutadoresResponse listar() {

        return ListarLutadoresResponse.builder().lutadores(lutadores).build();
    }

    public BuscarLutadorPorId buscarPorId(Long id) {

        for (Lutador lutador: lutadores){
            if (lutador.getId() == id){
                return BuscarLutadorPorId.builder().lutador(lutador).build();
            }
        }

        return null;
    }
}
