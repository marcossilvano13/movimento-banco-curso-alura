import java.util.Scanner;

public class Fatorial {
    static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite um numero para o fatorial: ");
        int numero = leitura.nextInt();
        int fatorial = numero;

        System.out.println("Fatorial de "+numero);
        for (int i = 1; i < numero ; i++) {
             fatorial *=  i;
        }
        System.out.println(fatorial);
    }
}
