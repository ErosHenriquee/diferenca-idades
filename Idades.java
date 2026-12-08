import java.util.Scanner;

public class Idades {
    public static void main (String [] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Qual é o seu nome? ");
        String nome1 = scanner.nextLine(); 
        System.out.println("Qual é a sua idade? ");
        int idade1 = scanner.nextInt(); 
        scanner.nextLine();

        System.out.println("Qual é o seu nome? ");
        String nome2 = scanner.nextLine(); 
        System.out.println("Qual é a sua idade? ");
        int idade2 = scanner.nextInt(); 

        int diferenca = Math.abs(idade1 - idade2);

        System.out.println("A diferença de idade entre " + nome1 + " e " + nome2 + " é de " + diferenca + "ano(s).");

        scanner.close();

    }
    
}
