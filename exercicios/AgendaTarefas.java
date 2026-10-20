
import java.util.ArrayList;
import java.util.Scanner;

class Tarefa {
    private String descricao;
    private int prioridade;

    public Tarefa(String descricao, int prioridade) {
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getPrioridade() {
        return prioridade;
    }

    @Override
    public String toString() {
        return "Tarefa: " + descricao + " | Prioridade: " + prioridade;
    }
}

public class AgendaTarefas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Tarefa> agenda = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n--- Agenda de Tarefas ---");
            System.out.println("1. Adicionar tarefas");
            System.out.println("2. Exibir todas as tarefas");
            System.out.println("3. Remover uma tarefa pela descricao");
            System.out.println("4. Exibir a tarefa de maior prioridade");
            System.out.println("5. Contar quantas tarefas existem na agenda");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite a descricao da tarefa: ");
                    String desc = scanner.nextLine();

                    System.out.print("Digite a prioridade da tarefa: ");
                    int prio = scanner.nextInt();
                    scanner.nextLine();

                    agenda.add(new Tarefa(desc, prio));
                    System.out.println("Tarefa adicionada com sucesso!");
                    break;

                case 2:
                    if (agenda.isEmpty()) {
                        System.out.println("A agenda esta vazia.");
                    } else {
                        System.out.println("\nLista de Tarefas:");

                        for (Tarefa t : agenda) {
                            System.out.println(t);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite a descricao da tarefa a remover: ");
                    String descRemover = scanner.nextLine();

                    boolean removido = agenda.removeIf(
                        t -> t.getDescricao().equalsIgnoreCase(descRemover)
                    );

                    if (removido) {
                        System.out.println("Tarefa removida com sucesso!");
                    } else {
                        System.out.println("Tarefa nao encontrada.");
                    }
                    break;

                case 4:
                    if (agenda.isEmpty()) {
                        System.out.println("A agenda esta vazia.");
                    } else {
                        Tarefa maiorPrio = agenda.get(0);

                        for (Tarefa t : agenda) {
                            if (t.getPrioridade() > maiorPrio.getPrioridade()) {
                                maiorPrio = t;
                            }
                        }

                        System.out.println(
                            "Tarefa com maior prioridade: " + maiorPrio
                        );
                    }
                    break;

                case 5:
                    System.out.println(
                        "Total de tarefas na agenda: " + agenda.size()
                    );
                    break;

                case 0:
                    System.out.println("A encerrar o programa...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}