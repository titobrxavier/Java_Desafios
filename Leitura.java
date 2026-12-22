import java.util.Scanner;
public class Leitura {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Olá, intrépido cinéfilo. Digite seu nome, por favor: ");
        String user = sc.nextLine();

        System.out.println("Digite seu filme favorito: ");
        String filme = sc.nextLine();
        System.out.println("Qual o ano de lançamento? ");
        int ano = sc.nextInt();
        System.out.println("Qual sua nota para o filme?");
        System.out.println("De 0 a 10");
        int nota = sc.nextInt();

        System.out.print("O filme favorito do usuário "+ user + " é: ");
        System.out.println(filme);
        System.out.println("Ano de lançamento: "+ ano);
        System.out.println("Nota do usuário: "+ nota);
    }
}
