import java.util.Scanner;

public class AtividadesCondicional {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        Scanner leitura2 = new Scanner(System.in);
      /*  System.out.println("Digite um numero: ");
        int numero = leitura.nextInt();
        if (numero >= 0){
            System.out.println("Numero Positivo");
        }else {
            System.out.println("Número Negativo");
        }*/
        System.out.println("Insira um numero: ");
        int numero1 = leitura.nextInt();
        System.out.println("Insira o segundo numero: ");
        int numero2 = leitura2.nextInt();

        if(numero1 == numero2){
            System.out.println("Números iguais");
        } else {
            System.out.println("Números diferentes");
        }

        if (numero1 != numero2) {
            if (numero1 > numero2) {
                System.out.println("Número " + numero1 + " é maior que o número " + numero2);
            } else {
                System.out.println("Número " + numero2 + " é maior que o número " + numero1);
            }
        }
    }
}
