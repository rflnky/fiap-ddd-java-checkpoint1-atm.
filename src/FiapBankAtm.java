import java.util.Scanner;

public class FiapBankAtm {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Solicita o Nome Completo
        System.out.print("Digite seu Nome Completo: ");
        String nomeCompleto = scanner.nextLine().trim();
        String primeiroNome = nomeCompleto.split(" ")[0];
        System.out.println("Bem-vindo(a), " + primeiroNome + "!");

        // Cadastro de Senha Forte
        String regexSenhaForte = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";
        String senhaCadastrada;

        System.out.println("\n--- Cadastro de Senha Forte ---");
        System.out.println("A senha deve ter no minimo 8 caracteres, ao menos 1 numero,");
        System.out.println("1 letra maiuscula e 1 caracter especial (!@#$%^&*()-_+=?><).");
        while (true) {
            System.out.print("Digite sua senha: ");
            senhaCadastrada = scanner.nextLine();

            if (senhaCadastrada.matches(regexSenhaForte)) {
                System.out.println("Senha cadastrada com sucesso!");
                break;
            } else {
                System.out.println("Senha fraca! Tente novamente.");
            }
        }
        // Autenticação  do Login
        System.out.println("\n--- Autenticacao ---");
        int tentativasRestantes = 3;
        boolean autenticado = false;

        while (tentativasRestantes > 0) {
            System.out.print("Digite sua senha para acessar o terminal: ");
            String senhaDigitada = scanner.nextLine();

            if (senhaDigitada.equals(senhaCadastrada)) {
                autenticado = true;
                System.out.println("Acesso autorizado!");
                break;
            } else {
                tentativasRestantes--;
                if (tentativasRestantes > 0) {
                    System.out.println("Senha incorreta! Tentativas restantes: " + tentativasRestantes);
                }
            }
        }
        if (!autenticado) {
            System.out.println("ACESSO BLOQUEADO");
            scanner.close();
            return;
        }

        //MENU Principal para Operações básicas
        double saldo = 0.00;
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n========== FIAP BANK ATM ==========");
            System.out.println("[ 1 ] Consultar Saldo");
            System.out.println("[ 2 ] Fazer Deposito");
            System.out.println("[ 3 ] Fazer Saque");
            System.out.println("[ 4 ] Sair");
            System.out.println("====================================");
            System.out.print("Escolha uma opcao: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                System.out.println("Opcao invalida! Digite um numero de 1 a 4.");
                scanner.next(); // limpa entrada invalida
                continue;
            }

            switch (opcao) {
                case 1:
                    // Consultar Saldo
                    System.out.printf("Seu saldo atual e: R$ %.2f%n", saldo);
                    break;

                case 2:
                    // Fazer Deposito
                    System.out.print("Digite o valor do deposito: R$ ");
                    if (scanner.hasNextDouble()) {
                        double valorDeposito = scanner.nextDouble();
                        if (valorDeposito > 0) {
                            saldo += valorDeposito;
                            System.out.printf("Deposito de R$ %.2f realizado com sucesso!%n", valorDeposito);
                            System.out.printf("Saldo atualizado: R$ %.2f%n", saldo);
                        } else {
                            System.out.println("Valor invalido! O deposito deve ser maior que zero.");
                        }
                    } else {
                        System.out.println("Valor invalido! Digite um numero valido.");
                        scanner.next(); // limpa entrada invalida
                    }
                    break;

                case 3:
                    // Fazer Saque
                    System.out.print("Digite o valor do saque: R$ ");
                    if (scanner.hasNextDouble()) {
                        double valorSaque = scanner.nextDouble();
                        if (valorSaque <= 0) {
                            System.out.println("Valor invalido! O saque deve ser maior que zero.");
                        } else if (valorSaque > saldo) {
                            System.out.println("Saldo insuficiente!");
                            System.out.printf("Seu saldo atual e: R$ %.2f%n", saldo);
                        } else {
                            saldo -= valorSaque;
                            System.out.printf("Saque de R$ %.2f realizado com sucesso!%n", valorSaque);
                            System.out.printf("Saldo atualizado: R$ %.2f%n", saldo);
                        }
                    } else {
                        System.out.println("Valor invalido! Digite um numero valido.");
                        scanner.next(); // limpa entrada invalida
                    }
                    break;

                case 4:
                    // Sair
                    System.out.println("O FIAP Bank agradece sua preferencia!");
                    break;

                default:
                    System.out.println("Opcao invalida! Digite um numero de 1 a 4.");
                    break;
            }
        }

        scanner.close();
    }
}