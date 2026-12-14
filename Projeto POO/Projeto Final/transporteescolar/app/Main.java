package com.transporteescolar.app;

import com.transporteescolar.exception.RegraNegocioException;
import com.transporteescolar.model.Aluno;
import com.transporteescolar.model.Motorista;
import com.transporteescolar.model.Rota;
import com.transporteescolar.model.Turno;
import com.transporteescolar.model.Veiculo;
import com.transporteescolar.service.TransporteService;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final TransporteService SERVICE = new TransporteService();

    public static void main(String[] args) {
        boolean executando = true;

        while (executando) {
            exibirMenu();
            String opcao = SCANNER.nextLine().trim();

            try {
                switch (opcao) {
                    case "1":
                        cadastrarMotorista();
                        break;
                    case "2":
                        cadastrarVeiculo();
                        break;
                    case "3":
                        cadastrarAluno();
                        break;
                    case "4":
                        cadastrarRota();
                        break;
                    case "5":
                        adicionarAlunoNaRota();
                        break;
                    case "6":
                        removerAlunoDaRota();
                        break;
                    case "7":
                        listarMotoristas();
                        break;
                    case "8":
                        listarVeiculos();
                        break;
                    case "9":
                        listarAlunos();
                        break;
                    case "10":
                        listarRotas();
                        break;
                    case "0":
                        executando = false;
                        System.out.println("Sistema encerrado.");
                        break;
                    default:
                        System.out.println("Opção inválida. Escolha um número do menu.");
                }
            } catch (RegraNegocioException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um número inteiro válido.");
            }
        }

        SCANNER.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE TRANSPORTE ESCOLAR ===");
        System.out.println("1  - Cadastrar motorista");
        System.out.println("2  - Cadastrar veículo");
        System.out.println("3  - Cadastrar aluno");
        System.out.println("4  - Cadastrar rota");
        System.out.println("5  - Adicionar aluno em uma rota");
        System.out.println("6  - Remover aluno de uma rota");
        System.out.println("7  - Listar motoristas");
        System.out.println("8  - Listar veículos");
        System.out.println("9  - Listar alunos");
        System.out.println("10 - Listar rotas e alunos alocados");
        System.out.println("0  - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarMotorista() {
        System.out.print("Nome do motorista: ");
        String nome = SCANNER.nextLine();
        System.out.print("Telefone: ");
        String telefone = SCANNER.nextLine();
        System.out.print("CNH: ");
        String cnh = SCANNER.nextLine();

        Motorista motorista = SERVICE.cadastrarMotorista(nome, telefone, cnh);
        System.out.println("Motorista cadastrado com sucesso: " + motorista);
    }

    private static void cadastrarVeiculo() {
        System.out.print("Placa: ");
        String placa = SCANNER.nextLine();
        System.out.print("Modelo: ");
        String modelo = SCANNER.nextLine();
        System.out.print("Capacidade máxima de lugares: ");
        int capacidade = Integer.parseInt(SCANNER.nextLine().trim());

        Veiculo veiculo = SERVICE.cadastrarVeiculo(placa, modelo, capacidade);
        System.out.println("Veículo cadastrado com sucesso: " + veiculo);
    }

    private static void cadastrarAluno() {
        System.out.print("Nome do aluno: ");
        String nome = SCANNER.nextLine();
        System.out.print("Telefone do responsável: ");
        String telefone = SCANNER.nextLine();
        System.out.print("Matrícula: ");
        String matricula = SCANNER.nextLine();
        System.out.print("Endereço: ");
        String endereco = SCANNER.nextLine();
        Turno turno = lerTurno();

        Aluno aluno = SERVICE.cadastrarAluno(nome, telefone, matricula, endereco, turno);
        System.out.println("Aluno cadastrado com sucesso: " + aluno);
    }

    private static void cadastrarRota() {
        System.out.print("Código da rota (ex: R01): ");
        String codigo = SCANNER.nextLine();
        System.out.print("Descrição/Trajeto: ");
        String descricao = SCANNER.nextLine();
        Turno turno = lerTurno();
        System.out.print("CNH do motorista: ");
        String cnh = SCANNER.nextLine();
        System.out.print("Placa do veículo: ");
        String placa = SCANNER.nextLine();

        Rota rota = SERVICE.cadastrarRota(codigo, descricao, turno, cnh, placa);
        System.out.println("Rota cadastrada com sucesso: " + rota);
    }

    private static void adicionarAlunoNaRota() {
        System.out.print("Código da rota: ");
        String codigo = SCANNER.nextLine();
        System.out.print("Matrícula do aluno: ");
        String matricula = SCANNER.nextLine();

        SERVICE.adicionarAlunoNaRota(codigo, matricula);
        Rota rota = SERVICE.buscarRota(codigo);
        System.out.println("Aluno adicionado! Vagas restantes na rota "
                + rota.getCodigo() + ": " + rota.getVagasDisponiveis());
    }

    private static void removerAlunoDaRota() {
        System.out.print("Código da rota: ");
        String codigo = SCANNER.nextLine();
        System.out.print("Matrícula do aluno: ");
        String matricula = SCANNER.nextLine();

        SERVICE.removerAlunoDaRota(codigo, matricula);
        System.out.println("Aluno removido da rota com sucesso.");
    }

    private static void listarMotoristas() {
        List<Motorista> lista = SERVICE.listarMotoristas();
        if (lista.isEmpty()) {
            System.out.println("Nenhum motorista cadastrado.");
            return;
        }
        System.out.println("\n--- Motoristas ---");
        for (Motorista m : lista) {
            System.out.println("- " + m);
        }
    }

    private static void listarVeiculos() {
        List<Veiculo> lista = SERVICE.listarVeiculos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }
        System.out.println("\n--- Veículos ---");
        for (Veiculo v : lista) {
            System.out.println("- " + v);
        }
    }

    private static void listarAlunos() {
        List<Aluno> lista = SERVICE.listarAlunos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        System.out.println("\n--- Alunos ---");
        for (Aluno a : lista) {
            System.out.println("- " + a);
        }
    }

    private static void listarRotas() {
        List<Rota> lista = SERVICE.listarRotas();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma rota cadastrada.");
            return;
        }
        System.out.println("\n--- Rotas ---");
        for (Rota r : lista) {
            System.out.println("- " + r + " | Vagas livres: " + r.getVagasDisponiveis());
            if (r.getAlunos().isEmpty()) {
                System.out.println("    (Nenhum aluno alocado)");
            } else {
                for (Aluno a : r.getAlunos()) {
                    System.out.println("    * " + a);
                }
            }
        }
    }

    private static Turno lerTurno() {
        while (true) {
            System.out.println("Selecione o turno: 1 - MATUTINO | 2 - VESPERTINO | 3 - INTEGRAL");
            System.out.print("Turno: ");
            String escolha = SCANNER.nextLine().trim();
            switch (escolha) {
                case "1":
                    return Turno.MATUTINO;
                case "2":
                    return Turno.VESPERTINO;
                case "3":
                    return Turno.INTEGRAL;
                default:
                    System.out.println("Opção de turno inválida. Tente novamente.");
            }
        }
    }
}