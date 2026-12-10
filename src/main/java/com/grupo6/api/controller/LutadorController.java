package com.grupo6.api.controller;

import com.grupo6.api.Response.*;
import com.grupo6.api.Service.EquipeService;
import com.grupo6.api.Service.LutadorService;
import com.grupo6.api.domain.Equipe;
import com.grupo6.api.domain.Lutador;
import com.grupo6.api.request.AlterarLutadorRequest;
import lombok.RequiredArgsConstructor;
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
    ResponseEntity<AdicionarLutadorResponse> adicionar(@RequestBody Lutador adicinarLutador) {
        return ResponseEntity.ok(lutadorService.adiconar(adicinarLutador));
    }

    @GetMapping("/equipes/lutadores")
    ResponseEntity<ListarLutadoresResponse> listar() {
        return ResponseEntity.ok(lutadorService.listar());
    }

    @GetMapping("/lutadores/{id}")
    ResponseEntity<BuscarLutadorPorId> buscarPorId(@PathVariable("id") Long id) {
        return ResponseEntity.ofNullable(lutadorService.buscarPorId(id));
    }

    @PutMapping("/lutadores/{id}")
    ResponseEntity<AlterarLutadorResponse> alterar(@PathVariable("id") Long id, @RequestBody AlterarLutadorRequest lutador) {
        return ResponseEntity.ofNullable(lutadorService.alterar(id, lutador));
    }

    @PutMapping("/lutadores/ordem-combate")
    ResponseEntity<OrdemCombateResponse> ordemCombate(@RequestBody Lutador lutador) {
        return ResponseEntity.ofNullable(lutadorService.ordemCombate(lutador));
    }

    @DeleteMapping("/equipes/{id}")
    ResponseEntity<DeleteResponse> DeletarEquipe(@PathVariable("id") Long id) {
        return ResponseEntity.ofNullable(equipeService.deletarEquipe(id));
    }

}
