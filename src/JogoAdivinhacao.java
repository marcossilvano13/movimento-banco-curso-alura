import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int numeroAleatorio = new Random().nextInt(100);
        int numero;
        int tentativas = 0;

      //  System.out.println(numeroAleatorio);

        for (int i = 0; i < 5; i++) {
            System.out.println("Faça uma tentativa: ");
            numero = leitura.nextInt();
            tentativas++;
            if (numero < numeroAleatorio){
                System.out.println("Número informado é menor que o Número Gerado");
            } else if (numero > numeroAleatorio){
                System.out.println("Número informado é maior que o Número Gerado");
            }else {
                break;
            }

            if (tentativas == 5){
                tentativas++;
            }

        }

        if (tentativas <=5){
            System.out.println("Você acertou o número "+numeroAleatorio+" em "+tentativas+" tentativas");
        }else {
            System.out.println("Você não acertou o número. O número era: "+numeroAleatorio);
        }
    }
}
