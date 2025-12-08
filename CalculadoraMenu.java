import java.util.Scanner;

public class CalculadoraMenu {
    public CalculadoraMenu() {
        super();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma op\u00e7\u00e3o: ");
            opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    System.out.print("Digite o primeiro n\u00famero: ");
                    double num1 = scanner.nextDouble();
                    System.out.print("Digite o segundo n\u00famero: ");
                    double num2 = scanner.nextDouble();
                    double resultado = num1 + num2;
                    System.out.println("Resultado: " + resultado);
                    break;
                case 2:
                    System.out.print("Digite o primeiro n\u00famero: ");
                    double num1 = scanner.nextDouble();
                    System.out.print("Digite o segundo n\u00famero: ");
                    double num2 = scanner.nextDouble();
                    double resultado = num1 - num2;
                    System.out.println("Resultado: " + resultado);
                    break;
                case 3:
                    System.out.print("Digite o primeiro n\u00famero: ");
                    double num1 = scanner.nextDouble();
                    System.out.print("Digite o segundo n\u00famero: ");
                    double num2 = scanner.nextDouble();
                    double resultado = num1 * num2;
                    System.out.println("Resultado: " + resultado);
                    break;
                case 4:
                    System.out.print("Digite o primeiro n\u00famero: ");
                    double num1 = scanner.nextDouble();
                    System.out.print("Digite o segundo n\u00famero: ");
                    double num2 = scanner.nextDouble();
                    if (num2 != 0.0) {
                        double resultado = num1 / num2;
                        System.out.println("Resultado: " + resultado);
                    } else {
                        System.out.println("Erro: divis\u00e3o por zero n\u00e3o \u00e9 permitida!");
                    }
                    break;
                case 5:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Op\u00e7\u00e3o inv\u00e1lida! Tente novamente.");
            }
        } while(opcao != 5);

        scanner.close();
    }
}
