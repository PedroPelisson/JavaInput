import java.util.Scanner;

public class Input {
    public static void main (String[] args) {
        System.out.println("Olá. Boas vindas.");
        System.out.println("Qual seu none?");
        Scanner scanNome = new Scanner(System.in);
        String nome = scanNome.next();

        System.out.println("Qual o seu CPF?");
        Scanner scanCPF = new Scanner(System.in);
        String CPF = scanCPF.next();

        System.out.println("Qual a sua idade?");
        Scanner scanIdade = new Scanner(System.in);
        int idade = scanIdade.nextInt();

        System.out.println("Qual o seu peso?");
        Scanner scanPeso = new Scanner(System.in);
        double peso = scanPeso.nextDouble();

        System.out.println("Qual a sua altura?");
        Scanner scanAltura = new Scanner(System.in);
        double altura = scanAltura.nextDouble();

        System.out.println("Qual o seu estado civil?");
        Scanner scanEC = new Scanner(System.in);
        String ec = scanEC.next();

        System.out.println("Seu nome é " + nome + ". Seu CPF é " + CPF + ". Sua idade é " + idade + ". Seu peso é " + peso + ". Sua altura é " + altura + ". Seu Estado civil é :" + ec);
    }

}
