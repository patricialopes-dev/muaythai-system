import model.Aluno;
import model.Pagamento;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Aluno> listaAlunos = new ArrayList<>();
        ArrayList<Pagamento> listaPagamentos = new ArrayList<>();

        int opcao = 0;

        while (opcao != 8) {

            System.out.println("\n=== SISTEMA ACADEMIA ===");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Inativar aluno");
            System.out.println("4 - Pesquisar aluno por nome");
            System.out.println("5 - Registrar pagamento");
            System.out.println("6 - Ver histórico de pagamentos");
            System.out.println("7 - Mostrar inadimplentes");
            System.out.println("8 - Sair");

            System.out.print("Escolha uma opcao: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            // CADASTRAR ALUNO
            if (opcao == 1) {

                System.out.println("\n=== CADASTRO DE ALUNO ===");

                System.out.print("Nome: ");
                String nome = scanner.nextLine();

                System.out.print("Idade: ");
                int idade = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Faixa: ");
                String faixa = scanner.nextLine();

                System.out.print("Telefone: ");
                String telefone = scanner.nextLine();

                System.out.print("Plano: ");
                String plano = scanner.nextLine();

                System.out.print("Data de inicio: ");
                String dataInicio = scanner.nextLine();

                boolean ativo = true;

                Aluno aluno = new Aluno(
                        nome,
                        idade,
                        faixa,
                        telefone,
                        plano,
                        dataInicio,
                        ativo
                );

                listaAlunos.add(aluno);

                System.out.println("\nAluno cadastrado com sucesso!");

            }

            // LISTAR ALUNOS
            else if (opcao == 2) {

                System.out.println("\n=== LISTA DE ALUNOS ===");

                if (listaAlunos.isEmpty()) {

                    System.out.println("Nenhum aluno cadastrado.");

                } else {

                    for (Aluno a : listaAlunos) {

                        a.exibirDados();
                        System.out.println("-------------------");

                    }

                }

            }

            // INATIVAR ALUNO
            else if (opcao == 3) {

                if (listaAlunos.isEmpty()) {

                    System.out.println("Nenhum aluno cadastrado.");

                } else {

                    System.out.println("\n=== SELECIONE O ALUNO ===");

                    for (int i = 0; i < listaAlunos.size(); i++) {

                        System.out.println(
                                (i + 1) + " - " +
                                listaAlunos.get(i).getNome()
                        );

                    }

                    System.out.print("Digite o número do aluno: ");
                    int numero = scanner.nextInt();
                    scanner.nextLine();

                    if (numero >= 1 && numero <= listaAlunos.size()) {

                        Aluno alunoSelecionado =
                                listaAlunos.get(numero - 1);

                        alunoSelecionado.inativar();

                        System.out.println(
                                "Aluno inativado com sucesso."
                        );

                    } else {

                        System.out.println("Opção inválida.");

                    }

                }

            }

            // PESQUISAR POR NOME
            else if (opcao == 4) {

                if (listaAlunos.isEmpty()) {

                    System.out.println("Nenhum aluno cadastrado.");

                } else {

                    System.out.print("Digite o nome do aluno: ");
                    String nomeBusca = scanner.nextLine();

                    boolean encontrado = false;

                    for (Aluno a : listaAlunos) {

                        if (a.getNome().equalsIgnoreCase(nomeBusca)) {

                            a.exibirDados();
                            encontrado = true;

                        }

                    }

                    if (!encontrado) {

                        System.out.println("Aluno não encontrado.");

                    }

                }

            }

            // REGISTRAR PAGAMENTO
            else if (opcao == 5) {

                if (listaAlunos.isEmpty()) {

                    System.out.println("Nenhum aluno cadastrado.");

                } else {

                    System.out.println("\n=== SELECIONE O ALUNO ===");

                    for (int i = 0; i < listaAlunos.size(); i++) {

                        System.out.println(
                                (i + 1) + " - " +
                                listaAlunos.get(i).getNome()
                        );

                    }

                    System.out.print("Digite o número do aluno: ");
                    int numero = scanner.nextInt();
                    scanner.nextLine();

                    if (numero >= 1 && numero <= listaAlunos.size()) {

                        System.out.println("\nForma de pagamento:");
                        System.out.println("1 - Cartão de crédito");
                        System.out.println("2 - Cartão de débito");
                        System.out.println("3 - Pix");

                        System.out.print("Escolha a forma de pagamento: ");
                        int forma = scanner.nextInt();
                        scanner.nextLine();

                        String formaPagamento = "";

                        if (forma == 1) {

                            formaPagamento = "Cartão de crédito";

                            System.out.println(
                                    "Pagamento realizado com Cartão de crédito."
                            );

                        } else if (forma == 2) {

                            formaPagamento = "Cartão de débito";

                            System.out.println(
                                    "Pagamento realizado com Cartão de débito."
                            );

                        } else if (forma == 3) {

                            formaPagamento = "Pix";

                            System.out.println(
                                    "Pagamento realizado via Pix."
                            );

                        } else {

                            System.out.println(
                                    "Forma de pagamento inválida."
                            );

                        }

                        Pagamento pagamento = new Pagamento(
                                listaAlunos.get(numero - 1).getNome(),
                                formaPagamento
                        );

                        listaPagamentos.add(pagamento);

                        listaAlunos.get(numero - 1).pagarMensalidade();

                    } else {

                        System.out.println("Aluno não encontrado.");

                    }

                }

            }

            // HISTÓRICO DE PAGAMENTOS
            else if (opcao == 6) {

                System.out.println("\n=== HISTÓRICO DE PAGAMENTOS ===");

                if (listaPagamentos.isEmpty()) {

                    System.out.println("Nenhum pagamento registrado.");

                } else {

                    for (Pagamento p : listaPagamentos) {

                        p.exibirPagamento();
                        System.out.println("-------------------");

                    }

                }

            }

            // INADIMPLENTES
            else if (opcao == 7) {

                System.out.println("\n=== ALUNOS INADIMPLENTES ===");

                boolean encontrouInadimplente = false;

                for (Aluno a : listaAlunos) {

                    if (!a.isPagamentoEmDia()) {

                        a.exibirDados();
                        System.out.println("-------------------");

                        encontrouInadimplente = true;

                    }

                }

                if (!encontrouInadimplente) {

                    System.out.println("Nenhum aluno inadimplente.");

                }

            }

            // SAIR
            else if (opcao == 8) {

                System.out.println("Saindo do sistema...");

            }

            else {

                System.out.println("Opcao invalida.");

            }

        }

        scanner.close();

    }

}