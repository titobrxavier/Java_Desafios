public class Desafio1 {
    public static void main (String [] args) {
        double nota1 = 8.1;
        double nota2 = 5;
        double media = (nota1 + nota2) / 2;
        System.out.println("A média é " + media + ".");

        double a = 9.5;
        int b = (int) (a);
        System.out.println(b);

        char letra = 'A';
        String palavra = " Mclaren é paia";
        System.out.println(letra + palavra);

        double precoProduto = 29.99;
        int quantidade = 3;
        double total = precoProduto * quantidade;
        String mensagem = "O valor total da compra é R$" + total;
        System.out.println(mensagem);

        double valorEmDolares = 100.50;
        double taxaDeConversao = 4.94;
        double valorEmReais = valorEmDolares * taxaDeConversao;
        System.out.println("O valor em reais é: " + valorEmReais);

        double precoOriginal = 150.0;
        double percentualDesconto = 10.0;
        double valorDesconto = (percentualDesconto / 100.0) * precoOriginal;
        double novoPreco = precoOriginal - valorDesconto;
        System.out.println("Preço original: R$" + precoOriginal);
        System.out.println("Desconto: R$" + valorDesconto);
        System.out.println("Novo preço com desconto: R$" + novoPreco);
    }
}
