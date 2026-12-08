package com.grupo6.api.Service;

import com.grupo6.api.domain.Equipe;
import com.grupo6.api.domain.Lutador;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class EquipeService {

    public List<Equipe> equipes = new ArrayList<>();


    public List<Equipe> listarEquipes() {
        return equipes;
    }
}
