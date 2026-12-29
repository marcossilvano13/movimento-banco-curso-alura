public class Media {
    static void main(String[] args) {
        double nota1 = 9.50;
        double nota2 = 6.00;
        double media = (nota1 + nota2)/2;
        System.out.println(media);


        int mediaInt = (int) media;
        System.out.println(mediaInt);

        char letra = 'O';
        String nome = "Marcos";
        System.out.println(letra+" "+nome);

        double precoProduto = 1.99;
        int quantidade = 10;
        System.out.println(precoProduto *  quantidade);

        double valorEmDolares = 5.30;
        System.out.println(valorEmDolares*4.94);

        double precoOriginal = 59.99;
        double percentualDesconto = 10;
        System.out.println(precoOriginal - (precoOriginal*percentualDesconto));
    }
}
