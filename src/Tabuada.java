import java.util.Scanner;

public class Tabuada {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int numero = leitura.nextInt();

        for (int i = 1; i < 11; i++) {
            System.out.println(numero+" x "+i+" = "+numero*i);
        }
    }
}
