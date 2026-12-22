import java.util.Scanner;

public class Desafio3 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        // Desafio 1

        double input = 0;
        System.out.println("Digite um número");
        input = sc.nextDouble();
        if(input >= 0){
            System.out.println("O número " + input+  " é positivo");
        }
        else{
            System.out.println("O número "+ input+ " é negativo");
        }

        // Desafio 2

        int compara1 = 0;
        int compara2 = 0;
        System.out.println("Digite dois números inteiros");
            compara1 = sc.nextInt();
            compara2 = sc.nextInt();

        if(compara1 == compara2){
            System.out.println("Os dois números são iguais");
        }
        else if(compara1 <= compara2){
            System.out.println("O primeiro número, "+ compara1 +" é menor que o segundo, "+ compara2 +". ");
        }
        else if(compara1 >= compara2){
            System.out.println("O primeiro número, "+ compara1 +" é maior que o segundo, "+ compara2 +". ");
        }

        // Desafio 3

        int opcao = 0;
        System.out.println("Digite 1 para calcular a área de um quadrado e 2 para calcular a área de um circulo.");
        opcao = sc.nextInt();
        if(opcao == 1){
            System.out.println("Digite o lado do quadrado, em centímetros");
            double lado = sc.nextDouble();
            System.out.println("A área do círculo é "+ Math.pow(lado, 2) + " cm².");
        }
        if(opcao == 2){
            System.out.println("Digite o raio do círculo, em centímetros");
            double raio = sc.nextDouble();
            System.out.println("A área do círculo é "+ Math.PI*Math.pow(raio, 2) + " cm².");
        }



        // Desafio 4

        System.out.println("Digite um número para ver a tabuada deste!");
        int numtab = sc.nextInt();
        int tab = 0;
        System.out.println("Segue a tabuada do número " + numtab + ":");
        for(int i = 1; i < 11; i++){
            tab = numtab*i;
            System.out.println(tab);
        }


        // Desafio 5
        System.out.println("Digite um número para ver se é par ou ímpar!");
        int parou = sc.nextInt();
        if(parou%2 == 0){
            System.out.println("O número é par!");
        }
        else{
            System.out.println("O número é ímpar!");
        }

        // Desafio 6
        System.out.println("Digite um número para calcular seu fatorial!");
        int fato = sc.nextInt();
        int fat = fato;
        for(int i = fato - 1; i > 0; i --){
            fat = fat*i;
        }
        System.out.println("O fatorial do n1umero "+ fato + " é " + fat + ".");





    }
}
