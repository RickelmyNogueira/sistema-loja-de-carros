import com.garagemdecarros.entity.Carro;

import java.util.Scanner;

public class garagemCarros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Carro[][] garagem = new Carro[50][50];


        int escolha;
        loopexterno:
        for (int i = 0; i < garagem.length; i++) {
            for (int j = 0; j < garagem.length; j++) {
                System.out.println("Escolha um opção: ");
                System.out.print("Adicionar carros (1) | Finalizar programa (2): ");
                escolha = scanner.nextInt();

                if (escolha == 1) {
                    System.out.println("Cadastre o carro para a vaga [" + i + "][" + j + "]");

                    scanner.nextLine();

                    System.out.print("Digite o nome do carro: ");
                    String nomeDigitado = scanner.nextLine();
                    System.out.print("Digite a marca do carro: ");
                    String marcaDigitada = scanner.nextLine();
                    System.out.print("Digite a cor do carro: ");
                    String corDigitada = scanner.nextLine();
                    System.out.print("Digite o pais de origem do carro: ");
                    String paisDigitado = scanner.nextLine();
                    System.out.print("Digite o preço do carro: ");
                    Double precoDigitado = scanner.nextDouble();
                    System.out.print("Digite o ano do carro: ");
                    int anoDigitado = scanner.nextInt();
                    System.out.print("Digite a quilometragem do carro: ");
                    Double quilometragemDigitado = scanner.nextDouble();
                    Carro meuNovoCarro = new Carro(nomeDigitado, marcaDigitada, corDigitada, paisDigitado, precoDigitado, anoDigitado, quilometragemDigitado);
                    garagem[i][j] = meuNovoCarro;

                } else if (escolha !=1){
                    System.out.println("Você saiu do sistema");
                    break loopexterno;
                }
            }
        }

        System.out.println("RELATÓRIO DA GARAGEM");

        int quantidadeCarros = 0;
        double precoTotal = 0.0;

        for (int i = 0; i <garagem.length; i++){
            for (int j = 0; j < garagem.length; j++){

                Carro carroAtual = garagem[i][j];

                if (carroAtual != null){
                    System.out.println("- "+carroAtual.getNome());

                    quantidadeCarros++;
                    precoTotal += carroAtual.getPreco();

                }
            }
        }

        System.out.println("Total de carros: " +quantidadeCarros);
        System.out.println("Preço total de carros: "+ precoTotal);

        scanner.close();
    }
}