public class Condicional {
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


        String salamaleco;
        int dia = 3;
        String nomeDia;

        switch (dia) {
            case 2025:
                salamaleco = " é slop";
                break;
            case 2024:
                salamaleco = "ok";
                break;
            case 2023:
                salamaleco = "vale se for oppenheimer";
                break;
            case 2022:
                salamaleco = "produzido na pandemia";
                break;
            case 2021:
                salamaleco = "fim da Marvel e ascencao da a24";
                break;
            case 2020:
                salamaleco = "ninguem viu esse filme no cinema";
                break;
            case 2019:
                salamaleco = "Ainda faziam cinema decente";
                break;
            default:
                salamaleco = "Classic";
                break;
        }

        System.out.println("O filme alugado da pra dizer que"  + salamaleco);


        }


    }

