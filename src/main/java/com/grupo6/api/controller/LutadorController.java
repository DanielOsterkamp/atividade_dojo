package com.grupo6.api.controller;

import com.grupo6.api.Response.*;
import com.grupo6.api.Service.EquipeService;
import com.grupo6.api.Service.LutadorService;
import com.grupo6.api.domain.Equipe;
import com.grupo6.api.request.adicinarLutador;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LutadorController {

    private final LutadorService lutadorService;
    private final EquipeService equipeService;

    @GetMapping("/equipes")
    ResponseEntity<List<Equipe>> listarEquipes() {
        return ResponseEntity.ok(equipeService.listarEquipes());
    }

    @PostMapping("/equipes/{id}")
    ResponseEntity<AdicionarLutadorResponse> adicionar(@RequestBody adicinarLutador adicinarLutador) {
        return ResponseEntity.ok(lutadorService.adiconar(adicinarLutador););
    }

    @GetMapping("/equipes/lutadores")
    ResponseEntity<ListarLutadoresResponse> listar() {
        return ResponseEntity.ok();
    }

    @GetMapping("/lutadores/{id}")
    ResponseEntity<BuscarLutadorPorId> buscarPorId() {
        return ResponseEntity.ok();
    }

    @PutMapping("/lutadores/{id}")
    ResponseEntity<AlterarLutadorResponse> alterar() {
        return ResponseEntity.ok();
    }

    @PutMapping("/lutadores/ordem-combate")
    ResponseEntity<OrdemCombateResponse> ordemCombate() {
        return ResponseEntity.ok();
    }

    @DeleteMapping("/equipes/{id}")
    ResponseEntity<DeleteResponse> DeletarEquipe() {
        return ResponseEntity.ok();
    }

}
