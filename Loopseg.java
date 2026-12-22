import java.util.Scanner;

public class Loopseg {

    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        double media = 0;
        double nota = 0;
        int totalNotas = 0;

        while (nota != -1) {
            System.out.println("Qual sua nota para o filme? (Digite -1 para encerrar o programa.");
            System.out.println("De 0 a 10");
            nota = sc.nextDouble();
            if(nota >= 0) {
                media += nota;
                totalNotas++;
            }
        }

        System.out.println("A média de avaliação do filme é: " + media/totalNotas + ". ");

    }
}



