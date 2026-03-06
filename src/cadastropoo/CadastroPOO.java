package cadastropoo; 

import java.io.IOException;
import java.util.Scanner;
import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;

public class CadastroPOO {

    public static void main(String[] args) {
        var repoFisica = new PessoaFisicaRepo();
        var repoJuridica = new PessoaJuridicaRepo();
        var opcao = -1;

        try (var scanner = new Scanner(System.in)) {
            while (opcao != 0) {
                System.out.println("===================================");
                System.out.println("1 - Incluir Pessoa");
                System.out.println("2 - Alterar Pessoa");
                System.out.println("3 - Excluir Pessoa");
                System.out.println("4 - Buscar pelo Id");
                System.out.println("5 - Exibir Todos");
                System.out.println("6 - Persistir Dados");
                System.out.println("7 - Recuperar Dados");
                System.out.println("0 - Finalizar Programa");
                System.out.println("===================================");
                
                System.out.print("Escolha uma opcao: ");
                opcao = scanner.nextInt();
                scanner.nextLine(); 

                if (opcao >= 1 && opcao <= 5) {
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    var tipo = scanner.nextLine().toUpperCase();

                    if (!tipo.equals("F") && !tipo.equals("J")) {
                        System.out.println("Tipo invalido!");
                        continue; 
                    }

                    // Novo Rule Switch: Mais limpo e sem necessidade de "break;"
                    switch (opcao) {
                        case 1 -> {
                            System.out.println("Digite o id da pessoa:");
                            var id = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Insira os dados...");
                            System.out.print("Nome: ");
                            var nome = scanner.nextLine();
                            if (tipo.equals("F")) {
                                System.out.print("CPF: ");
                                var cpf = scanner.nextLine();
                                System.out.print("Idade: ");
                                var idade = scanner.nextInt();
                                scanner.nextLine();
                                repoFisica.inserir(new PessoaFisica(cpf, idade, id, nome));
                                System.out.println("Pessoa Fisica incluida!");
                            } else {
                                System.out.print("CNPJ: ");
                                var cnpj = scanner.nextLine();
                                repoJuridica.inserir(new PessoaJuridica(cnpj, id, nome));
                                System.out.println("Pessoa Juridica incluida!");
                            }
                        }
                        case 2 -> {
                            System.out.println("Digite o id da pessoa:");
                            var idAlterar = scanner.nextInt();
                            scanner.nextLine();
                            if (tipo.equals("F")) {
                                var pf = repoFisica.obter(idAlterar);
                                if (pf != null) {
                                    System.out.println("Dados atuais:");
                                    pf.exibir();
                                    System.out.println("Insira os novos dados...");
                                    System.out.print("Nome: ");
                                    var nomeAlt = scanner.nextLine();
                                    System.out.print("CPF: ");
                                    var cpfAlt = scanner.nextLine();
                                    System.out.print("Idade: ");
                                    var idadeAlt = scanner.nextInt();
                                    scanner.nextLine();
                                    repoFisica.alterar(new PessoaFisica(cpfAlt, idadeAlt, idAlterar, nomeAlt));
                                    System.out.println("Pessoa Fisica alterada!");
                                } else {
                                    System.out.println("Pessoa não encontrada.");
                                }
                            } else {
                                var pj = repoJuridica.obter(idAlterar);
                                if (pj != null) {
                                    System.out.println("Dados atuais:");
                                    pj.exibir();
                                    System.out.println("Insira os novos dados...");
                                    System.out.print("Nome: ");
                                    var nomeAlt = scanner.nextLine();
                                    System.out.print("CNPJ: ");
                                    var cnpjAlt = scanner.nextLine();
                                    repoJuridica.alterar(new PessoaJuridica(cnpjAlt, idAlterar, nomeAlt));
                                    System.out.println("Pessoa Juridica alterada!");
                                } else {
                                    System.out.println("Pessoa não encontrada.");
                                }
                            }
                        }
                        case 3 -> {
                            System.out.println("Digite o id da pessoa:");
                            var idExcluir = scanner.nextInt();
                            scanner.nextLine();
                            if (tipo.equals("F")) {
                                repoFisica.excluir(idExcluir);
                                System.out.println("Pessoa Fisica excluida (se existia).");
                            } else {
                                repoJuridica.excluir(idExcluir);
                                System.out.println("Pessoa Juridica excluida (se existia).");
                            }
                        }
                        case 4 -> {
                            System.out.println("Digite o id da pessoa:");
                            var idBusca = scanner.nextInt();
                            scanner.nextLine();
                            if (tipo.equals("F")) {
                                var pf = repoFisica.obter(idBusca);
                                if (pf != null) pf.exibir();
                                else System.out.println("Pessoa não encontrada.");
                            } else {
                                var pj = repoJuridica.obter(idBusca);
                                if (pj != null) pj.exibir();
                                else System.out.println("Pessoa não encontrada.");
                            }
                        }
                        case 5 -> {
                            if (tipo.equals("F")) {
                                for (var pf : repoFisica.obterTodos()) pf.exibir();
                            } else {
                                for (var pj : repoJuridica.obterTodos()) pj.exibir();
                            }
                        }
                    }
                    
                } else if (opcao == 6) { // SALVAR
                    System.out.println("Digite o prefixo dos arquivos:");
                    var prefixo = scanner.nextLine();
                    try {
                        repoFisica.persistir(prefixo + ".fisica.bin");
                        repoJuridica.persistir(prefixo + ".juridica.bin");
                        System.out.println("Dados armazenados com sucesso!");
                    } catch (IOException e) {
                        System.out.println("Erro ao salvar arquivos: " + e.getMessage());
                    }

                } else if (opcao == 7) { // RECUPERAR
                    System.out.println("Digite o prefixo dos arquivos:");
                    var prefixo = scanner.nextLine();
                    try {
                        repoFisica.recuperar(prefixo + ".fisica.bin");
                        repoJuridica.recuperar(prefixo + ".juridica.bin");
                        System.out.println("Dados recuperados com sucesso!");
                    } catch (IOException | ClassNotFoundException e) {
                        System.out.println("Erro ao recuperar arquivos: " + e.getMessage());
                    }
                } else if (opcao != 0) {
                    System.out.println("Opcao invalida!");
                }
            }
            System.out.println("Finalizando o programa...");
        } 
    }
}