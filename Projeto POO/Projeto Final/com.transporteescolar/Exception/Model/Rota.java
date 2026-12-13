package com.transporteescolar.model;

import com.transporteescolar.exception.RegraNegocioException;
import com.transporteescolar.util.Validador;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Rota {

    private final String codigo;
    private String descricao;
    private Turno turno;
    private Motorista motorista;
    private Veiculo veiculo;
    private final List<Aluno> alunos = new ArrayList<>();

    public Rota(String codigo, String descricao, Turno turno, Motorista motorista, Veiculo veiculo) {
        this.codigo = Validador.exigirTexto(codigo, "Código da rota").toUpperCase();
        this.descricao = Validador.exigirTexto(descricao, "Descrição da rota");
        this.turno = Validador.exigirObjeto(turno, "Turno da rota");
        this.motorista = Validador.exigirObjeto(motorista, "Motorista");
        this.veiculo = Validador.exigirObjeto(veiculo, "Veículo");
    }

    public void adicionarAluno(Aluno aluno) {
        Validador.exigirObjeto(aluno, "Aluno");

        if (this.turno != Turno.INTEGRAL
                && aluno.getTurno() != Turno.INTEGRAL
                && aluno.getTurno() != this.turno) {
            throw new RegraNegocioException(
                    "O turno do aluno (" + aluno.getTurno() + ") é incompatível com o turno da rota (" + this.turno + ").");
        }

        boolean jaExiste = alunos.stream()
                .anyMatch(a -> a.getMatricula().equalsIgnoreCase(aluno.getMatricula()));
        if (jaExiste) {
            throw new RegraNegocioException("O aluno de matrícula " + aluno.getMatricula() + " já está nesta rota.");
        }

        if (alunos.size() >= veiculo.getCapacidadeMaxima()) {
            throw new RegraNegocioException(
                    "Capacidade máxima do veículo (" + veiculo.getCapacidadeMaxima() + " lugares) já foi atingida.");
        }

        alunos.add(aluno);
    }

    public boolean removerAluno(String matricula) {
        String mat = Validador.exigirTexto(matricula, "Matrícula");
        return alunos.removeIf(a -> a.getMatricula().equalsIgnoreCase(mat));
    }

    public int getVagasDisponiveis() {
        return veiculo.getCapacidadeMaxima() - alunos.size();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Turno getTurno() {
        return turno;
    }

    public Motorista getMotorista() {
        return motorista;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public List<Aluno> getAlunos() {
        return Collections.unmodifiableList(alunos);
    }

    @Override
    public String toString() {
        return "Rota " + codigo + " - " + descricao
                + " | Turno: " + turno
                + " | Motorista: " + motorista.getNome()
                + " | Veículo: " + veiculo.getModelo() + " (" + veiculo.getPlaca() + ")"
                + " | Ocupação: " + alunos.size() + "/" + veiculo.getCapacidadeMaxima();
    }
}