package com.grupo6.api.Response;


import com.grupo6.api.domain.Lutador;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BuscarLutadorPorId {
    private Lutador lutador;
}
