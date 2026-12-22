import java.util.Scanner;
public class Loop {

    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        double media = 0;
        double nota = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Qual sua nota para o filme?");
            System.out.println("De 0 a 10");
            nota = sc.nextDouble();
            media += nota;
        }

        System.out.println("A média de avaliação do filme é: " + media/3 + ". ");

    }
}


