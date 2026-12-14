package com.transporteescolar.model;

import com.transporteescolar.util.Validador;

public class Veiculo {

    private final String placa;
    private String modelo;
    private int capacidadeMaxima;

    public Veiculo(String placa, String modelo, int capacidadeMaxima) {
        this.placa = Validador.exigirTexto(placa, "Placa").toUpperCase();
        this.modelo = Validador.exigirTexto(modelo, "Modelo");
        this.capacidadeMaxima = Validador.exigirPositivo(capacidadeMaxima, "Capacidade máxima");
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = Validador.exigirTexto(modelo, "Modelo");
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(int capacidadeMaxima) {
        this.capacidadeMaxima = Validador.exigirPositivo(capacidadeMaxima, "Capacidade máxima");
    }

    @Override
    public String toString() {
        return modelo + " | Placa: " + placa + " | Capacidade: " + capacidadeMaxima + " lugares";
    }
}