import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Veiculo> list = new ArrayList<>();
        boolean sair = true;
        String modelo;
        String marca;
        int ano;

        while (sair) {
            System.out.println("************* Cadastro de Veiculos *************");
            System.out.println();
            System.out.println("1 - Cadastrar Carro");
            System.out.println("2 - Cadastrar Moto");
            System.out.println("3 - Exibir veículos");
            System.out.println("4 - Sair");
            System.out.println();
            System.out.print("Digite sua opção: ");
            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o Modelo do Carro: ");
                    modelo = scanner.next();
                    System.out.print("Digite a Marca do Carro: ");
                    marca = scanner.next();
                    System.out.print("Digite o ano do Carro: ");
                    ano = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Digite quantas porta o Carro tem : ");
                    int numPorta = scanner.nextInt();
                    Veiculo carro = new Carro(modelo, marca, ano, numPorta);
                    list.add(carro);
                    break;

                case 2:
                    System.out.print("Digite o Modelo da Moto : ");
                    modelo = scanner.next();
                    scanner.nextLine();
                    System.out.print("Digite a Marca da Moto: ");
                    marca = scanner.next();
                    scanner.nextLine();
                    System.out.print("Digite o ano da Moto: ");
                    ano = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("A moto possui capacete : ");
                    String temCapacete = scanner.next();
                    scanner.nextLine();
                    Veiculo moto = new Moto(modelo,marca,ano,temCapacete);
                    list.add(moto);
                    break;
                case 3:
                    if (list.isEmpty()){
                        System.out.println("Lista Vazia");
                    }else {
                        for (Veiculo veiculo : list) {
                            System.out.println(veiculo.exibirInfo());
                            System.out.println("---------------------------");
                        }

                    }
                    break;
                case 4:
                    sair = false;
                    System.out.println("Programa encerrado");
                    break;
                default:
                    System.out.println("Digite um valor do menu");
            }


        }
    }
}
