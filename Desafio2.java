import java.util.Random;
import java.util.Scanner;
public class Desafio2 {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);

        int aleat = new Random().nextInt(100);
        int palpite = 0;
        System.out.println("Vamos lá, hora de advinhar um número entre 0 e 100. ");
        int count = 0;

        while (palpite != aleat){
            palpite = sc.nextInt();
            count ++;
            if( palpite > aleat){
                System.out.println("O palpite é maior que o número a adivinhar. Tente novamente!");
            }
            if( palpite < aleat){
                System.out.println("O palpite é menor que o número a adivinhar. Tente novamente!");
            }
            if( palpite == aleat){
                break;
            }
        }
        System.out.println("Parabéns! Você descobriu o número misterioso com "+ count + " tentativas.");

    }
}
