//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao TitoFlix");
        System.out.println("Filme: Django Livre");

        int anoLancamento = 2012;
        System.out.println("Ano de lançamento: " + anoLancamento);
        boolean incluido = true;
        double notaIMDB = 8.5;
        String nomeFilme = "Django Livre";
        // média com as notas que eu tirei das voz da minha cabeça
        double media = (9.0 + 8.3 + 9.5) /3;
        System.out.println("A média de notas é " + media);
        String sinopse;
        sinopse = """ 
        Django Livre
        Tarantino retorna numa reimaginação do gênero de faroeste seu sanguinário e ousado estilo";
        Ano de laçamento: 
        """ + anoLancamento;
        System.out.println(sinopse);

        int classificacao = (int) (media / 2);
        System.out.println("A média é " + media +" e a classificacao é de " + classificacao + " estrelas. ");


    }
}