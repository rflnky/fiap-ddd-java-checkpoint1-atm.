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
    }
}
