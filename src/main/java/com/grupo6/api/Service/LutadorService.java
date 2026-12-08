package com.grupo6.api.Service;

import com.grupo6.api.Response.AdicionarLutadorResponse;
import com.grupo6.api.domain.Lutador;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LutadorService {
    List<Lutador> lutadores = new ArrayList<>();

    public AdicionarLutadorResponse adiconar() {
        lutadores.add(lutador);
    }
}
