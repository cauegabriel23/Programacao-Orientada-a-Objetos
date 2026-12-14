package com.transporteescolar.service;

import com.transporteescolar.exception.RegraNegocioException;
import com.transporteescolar.model.Aluno;
import com.transporteescolar.model.Motorista;
import com.transporteescolar.model.Rota;
import com.transporteescolar.model.Turno;
import com.transporteescolar.model.Veiculo;
import com.transporteescolar.util.Validador;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TransporteService {

    private final Map<String, Motorista> motoristas = new LinkedHashMap<>();
    private final Map<String, Veiculo> veiculos = new LinkedHashMap<>();
    private final Map<String, Aluno> alunos = new LinkedHashMap<>();
    private final Map<String, Rota> rotas = new LinkedHashMap<>();

    public Motorista cadastrarMotorista(String nome, String telefone, String cnh) {
        String cnhNormalizada = Validador.exigirTexto(cnh, "CNH").toUpperCase();
        if (motoristas.containsKey(cnhNormalizada)) {
            throw new RegraNegocioException("Já existe um motorista cadastrado com a CNH " + cnhNormalizada + ".");
        }
        Motorista motorista = new Motorista(nome, telefone, cnhNormalizada);
        motoristas.put(motorista.getCnh(), motorista);
        return motorista;
    }

    public Veiculo cadastrarVeiculo(String placa, String modelo, int capacidadeMaxima) {
        String placaNormalizada = Validador.exigirTexto(placa, "Placa").toUpperCase();
        if (veiculos.containsKey(placaNormalizada)) {
            throw new RegraNegocioException("Já existe um veículo cadastrado com a placa " + placaNormalizada + ".");
        }
        Veiculo veiculo = new Veiculo(placaNormalizada, modelo, capacidadeMaxima);
        veiculos.put(veiculo.getPlaca(), veiculo);
        return veiculo;
    }

    public Aluno cadastrarAluno(String nome, String telefone, String matricula, String endereco, Turno turno) {
        String matriculaNormalizada = Validador.exigirTexto(matricula, "Matrícula").toUpperCase();
        if (alunos.containsKey(matriculaNormalizada)) {
            throw new RegraNegocioException("Já existe um aluno cadastrado com a matrícula " + matriculaNormalizada + ".");
        }
        Aluno aluno = new Aluno(nome, telefone, matriculaNormalizada, endereco, turno);
        alunos.put(aluno.getMatricula(), aluno);
        return aluno;
    }

    public Rota cadastrarRota(String codigo, String descricao, Turno turno, String cnhMotorista, String placaVeiculo) {
        String codigoNormalizado = Validador.exigirTexto(codigo, "Código da rota").toUpperCase();
        if (rotas.containsKey(codigoNormalizado)) {
            throw new RegraNegocioException("Já existe uma rota cadastrada com o código " + codigoNormalizado + ".");
        }

        Validador.exigirObjeto(turno, "Turno da rota");

        String cnhNormalizada = Validador.exigirTexto(cnhMotorista, "CNH do motorista").toUpperCase();
        Motorista motorista = motoristas.get(cnhNormalizada);
        if (motorista == null) {
            throw new RegraNegocioException("Motorista com CNH " + cnhNormalizada + " não encontrado.");
        }

        String placaNormalizada = Validador.exigirTexto(placaVeiculo, "Placa do veículo").toUpperCase();
        Veiculo veiculo = veiculos.get(placaNormalizada);
        if (veiculo == null) {
            throw new RegraNegocioException("Veículo com placa " + placaNormalizada + " não encontrado.");
        }

        for (Rota existente : rotas.values()) {
            if (turnosConflitam(existente.getTurno(), turno)) {
                if (existente.getMotorista().getCnh().equals(motorista.getCnh())) {
                    throw new RegraNegocioException(
                            "O motorista já está alocado na rota " + existente.getCodigo() + " em turno conflitante.");
                }
                if (existente.getVeiculo().getPlaca().equals(veiculo.getPlaca())) {
                    throw new RegraNegocioException(
                            "O veículo já está alocado na rota " + existente.getCodigo() + " em turno conflitante.");
                }
            }
        }

        Rota rota = new Rota(codigoNormalizado, descricao, turno, motorista, veiculo);
        rotas.put(rota.getCodigo(), rota);
        return rota;
    }

    public void adicionarAlunoNaRota(String codigoRota, String matriculaAluno) {
        Rota rota = buscarRota(codigoRota);

        String matriculaNormalizada = Validador.exigirTexto(matriculaAluno, "Matrícula do aluno").toUpperCase();
        Aluno aluno = alunos.get(matriculaNormalizada);
        if (aluno == null) {
            throw new RegraNegocioException("Aluno com matrícula " + matriculaNormalizada + " não encontrado.");
        }

        for (Rota existente : rotas.values()) {
            if (!existente.getCodigo().equals(rota.getCodigo())
                    && turnosConflitam(existente.getTurno(), rota.getTurno())) {
                boolean emOutraRota = existente.getAlunos().stream()
                        .anyMatch(a -> a.getMatricula().equals(aluno.getMatricula()));
                if (emOutraRota) {
                    throw new RegraNegocioException(
                            "O aluno já está alocado na rota " + existente.getCodigo() + " em turno conflitante.");
                }
            }
        }

        rota.adicionarAluno(aluno);
    }

    public void removerAlunoDaRota(String codigoRota, String matriculaAluno) {
        Rota rota = buscarRota(codigoRota);
        boolean removido = rota.removerAluno(matriculaAluno);
        if (!removido) {
            throw new RegraNegocioException("Aluno não encontrado na rota " + rota.getCodigo() + ".");
        }
    }

    public Rota buscarRota(String codigoRota) {
        String codigoNormalizado = Validador.exigirTexto(codigoRota, "Código da rota").toUpperCase();
        Rota rota = rotas.get(codigoNormalizado);
        if (rota == null) {
            throw new RegraNegocioException("Rota com código " + codigoNormalizado + " não encontrada.");
        }
        return rota;
    }

    public List<Motorista> listarMotoristas() {
        return Collections.unmodifiableList(new ArrayList<>(motoristas.values()));
    }

    public List<Veiculo> listarVeiculos() {
        return Collections.unmodifiableList(new ArrayList<>(veiculos.values()));
    }

    public List<Aluno> listarAlunos() {
        return Collections.unmodifiableList(new ArrayList<>(alunos.values()));
    }

    public List<Rota> listarRotas() {
        return Collections.unmodifiableList(new ArrayList<>(rotas.values()));
    }

    private boolean turnosConflitam(Turno t1, Turno t2) {
        return t1 == t2 || t1 == Turno.INTEGRAL || t2 == Turno.INTEGRAL;
    }
}