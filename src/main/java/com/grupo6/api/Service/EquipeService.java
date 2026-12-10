package com.grupo6.api.Service;

import com.grupo6.api.Response.DeleteResponse;
import com.grupo6.api.domain.Equipe;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor

public class EquipeService {

    public List<Equipe> equipes = new ArrayList<>();

    public List<Equipe> listarEquipes() {
        return equipes;
    }

    public DeleteResponse deletarEquipe(Long id) {

        for (Equipe equipe: equipes){
            if (Objects.equals(equipe.getId(), id)){
                equipes.remove(equipe);
                return DeleteResponse.builder().id(id).build();
            }
        }
            return null;

    }
}
