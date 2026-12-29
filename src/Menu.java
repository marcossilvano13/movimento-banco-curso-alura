import java.util.Scanner;

public class Menu {
    static void main(String[] args) {
        /*Crie um menu que oferece duas opções ao usuário: "1.
        Calcular área do quadrado" e "2. Calcular área do círculo".
        Solicite a escolha do usuário e realize o cálculo da área com base na opção selecionada.
         */
        Scanner leitura = new Scanner(System.in);
        double area = 0;
        System.out.println("Digite a opção desejada: \n1 - Quadrado\n2- Circulo");
        int i = leitura.nextInt();
        switch (i){
            case 1:
                Scanner lado = new Scanner(System.in);
                System.out.println("Digite o lado do Quadrado: ");
                double ladoQuadrado = lado.nextDouble();
                area += ladoQuadrado * ladoQuadrado;
                System.out.println("Área do Quadrado: "+area);
                break;
            case 2:
                Scanner raio = new Scanner(System.in);
                System.out.println("Digite o raio do Circulo: ");
                double raioCirculo = raio.nextDouble();
                area += raioCirculo * raioCirculo * 3.14;
                System.out.println("Área do círculo: "+area);
                break;
            default:
                System.out.println("Inválido");
        }
    }
}
