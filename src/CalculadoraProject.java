import java.util.Scanner;

// Classe que representa a operação matemática
class Operacao {
    private double numero1;
    private double numero2;
    private String operador;

    public Operacao(double numero1, String operador, double numero2) {
        this.numero1 = numero1;
        this.operador = operador;
        this.numero2 = numero2;
    }

    public double calcular() {
        switch (operador) {
            case "+":
                return numero1 + numero2;
            case "-":
                return numero1 - numero2;
            case "x":
            case "*":
                return numero1 * numero2;
            case "/":
                if (numero2 != 0) {
                    return numero1 / numero2;
                } else {
                    throw new ArithmeticException("Divisão por zero não permitida!");
                }
            default:
                throw new IllegalArgumentException("Operador inválido: " + operador);
        }
    }

    public void mostrarResultado() {
        try {
            double resultado = calcular();
            System.out.println("Número 1: " + numero1);
            System.out.println("Número 2: " + numero2);
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

// Classe principal que executa a calculadora
public class CalculadoraProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Digite o primeiro número: ");
            double num1 = sc.nextDouble();

            System.out.print("Qual operação deseja realizar? (+, -, x, /): ");
            String op = sc.next();

            System.out.print("Digite o segundo número: ");
            double num2 = sc.nextDouble();

            Operacao operacao = new Operacao(num1, op, num2);
            operacao.mostrarResultado();

            System.out.print("Deseja realizar outra conta? (s/n): ");
            String continuar = sc.next();

            if (continuar.equalsIgnoreCase("n") || continuar.equalsIgnoreCase("não")) {
                System.out.println("Obrigado por usar a calculadora!");
                break;
            }
        }
    }
}
