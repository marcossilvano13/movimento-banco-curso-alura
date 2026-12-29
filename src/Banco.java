import java.util.Scanner;

public class Banco {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite o nome do cliente: ");
        String nome = leitura.nextLine();
        System.out.println("Digite o tipo de conta: ");
        String tipoConta = leitura.nextLine();
        double saldoConta = -1;
        while (saldoConta < 0){
            System.out.println("Digite o saldo inicial: ");
            saldoConta = leitura.nextDouble();
        }

        String menu = """
                1 - Consultar saldo
                2 - Transferir valor
                3 - Receber valor
                4 - Sair
                """;
        int opcao = 0;
        double valor = 0;



        System.out.println("*****************************************");
            System.out.println("Nome do Cliente: "+nome);
            System.out.println("Tipo de Conta: "+tipoConta);
            System.out.println(String.format("Saldo na Conta: R$%.2f \n",saldoConta));
            System.out.println("*****************************************");


        while (opcao != 4){
            System.out.println(menu);
            System.out.println("Digite a opção desejada: ");
            opcao = leitura.nextInt();
            switch (opcao){
                case 1:
                    System.out.println("Nome do Cliente: "+nome);
                    System.out.println("Tipo de Conta: "+tipoConta);
                    System.out.println(String.format("Saldo na Conta: R$%.2f \n",saldoConta));
                    break;
                case 2:
                    System.out.println("Digite a quantidade a ser transferida: ");
                    valor = leitura.nextDouble();
                    if (valor <=0){
                        System.out.println("Digite um valor maior que zero!");
                    }else {
                        if (valor <= saldoConta){
                            saldoConta -= valor;
                            System.out.println(String.format("Valor de R$%.2f transferido e o Saldo atual é de R$%.2f \n",valor,saldoConta));
                        }else {
                            System.out.println("Valor maior que o saldo em conta");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Digite o valor recebido: ");
                    valor = leitura.nextDouble();
                    if (valor <= 0){
                        System.out.println("Digite valor maior que zero!");
                    }else {
                        saldoConta += valor;
                        System.out.println(String.format("Valor de R$%.2f depositado e o Saldo atual é de R$%.2f \n",valor,saldoConta));
                    }
                    break;
                case 4:
                    System.out.println("Saindo do sistema!");
                    break;
                default:
                    System.out.println("Opção Inválida!");
            }
        }
    }
}
