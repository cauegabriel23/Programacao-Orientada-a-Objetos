package com.transporteescolar.model;

import com.transporteescolar.util.Validador;

public class Motorista extends Pessoa {

    private final String cnh;

    public Motorista(String nome, String telefone, String cnh) {
        super(nome, telefone);
        this.cnh = Validador.exigirTexto(cnh, "CNH").toUpperCase();
    }

    public String getCnh() {
        return cnh;
    }

    @Override
    public String getIdentificacao() {
        return "CNH: " + cnh;
    }
}