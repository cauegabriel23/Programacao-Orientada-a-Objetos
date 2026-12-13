package com.transporteescolar.model;

import com.transporteescolar.util.Validador;

public class Aluno extends Pessoa {

    private final String matricula;
    private String endereco;
    private Turno turno;

    public Aluno(String nome, String telefone, String matricula, String endereco, Turno turno) {
        super(nome, telefone);
        this.matricula = Validador.exigirTexto(matricula, "Matrícula").toUpperCase();
        this.endereco = Validador.exigirTexto(endereco, "Endereço");
        this.turno = Validador.exigirObjeto(turno, "Turno");
    }

    public String getMatricula() {
        return matricula;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = Validador.exigirTexto(endereco, "Endereço");
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = Validador.exigirObjeto(turno, "Turno");
    }

    @Override
    public String getIdentificacao() {
        return "Matrícula: " + matricula;
    }

    @Override
    public String toString() {
        return super.toString() + " | Turno: " + turno + " | Endereço: " + endereco;
    }
}
