package com.grupo6.api.Service;

import com.grupo6.api.Response.AdicionarLutadorResponse;
import com.grupo6.api.Response.AlterarLutadorResponse;
import com.grupo6.api.Response.BuscarLutadorPorId;
import com.grupo6.api.Response.ListarLutadoresResponse;
import com.grupo6.api.Response.OrdemCombateResponse;
import com.grupo6.api.domain.Lutador;
import com.grupo6.api.request.AlterarLutadorRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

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
        Lutador lutador = encontrarPorId(id);
        if (lutador == null) {
            return null;
        }

        return BuscarLutadorPorId.builder().lutador(lutador).build();
    }

    public AlterarLutadorResponse alterar(Long id, AlterarLutadorRequest dados) {
        Lutador lutador = encontrarPorId(id);
        if (lutador == null) {
            return null;
        }

        lutador.setNome(dados.getNome());
        lutador.setElemento(dados.getElemento());
        lutador.setHabilidades(dados.getHabilidades());
        lutador.setOrdemCombate(dados.getOrdemCombate());

        return AlterarLutadorResponse.builder().id(lutador.getId()).build();
    }

    public OrdemCombateResponse ordemCombate(Lutador dados) {
        Lutador lutador = encontrarPorId(dados.getId());
        if (lutador == null) {
            return null;
        }

        lutador.setOrdemCombate(dados.getOrdemCombate());

        return OrdemCombateResponse.builder().id(lutador.getId()).build();
    }

    private Lutador encontrarPorId(Long id) {
        for (Lutador lutador : lutadores) {
            if (lutador.getId() == id) {
                return lutador;
            }
        }

        return null;
    }
}
