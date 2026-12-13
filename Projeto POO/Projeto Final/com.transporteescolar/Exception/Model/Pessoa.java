package com.transporteescolar.model;

import com.transporteescolar.util.Validador;

public abstract class Pessoa {

    private String nome;
    private String telefone;

    public Pessoa(String nome, String telefone) {
        this.nome = Validador.exigirTexto(nome, "Nome");
        this.telefone = Validador.exigirTexto(telefone, "Telefone");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = Validador.exigirTexto(nome, "Nome");
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = Validador.exigirTexto(telefone, "Telefone");
    }

    public abstract String getIdentificacao();

    @Override
    public String toString() {
        return nome + " (" + getIdentificacao() + ") | Tel: " + telefone;
    }
}