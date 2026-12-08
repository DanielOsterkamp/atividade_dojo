package com.grupo6.api.Response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BuscarLutadorPorId {
    private long id;
    private String nome;
}
