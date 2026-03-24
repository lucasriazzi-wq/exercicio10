// Nome: Lucas Riazzi Silva Oliveira
// Matrícula: 1261944618

import java.util.Scanner;

public class exercicio10 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int distancia;
        int velocidadeMedia;

        System.out.println("\nPrograma que calcula o tempo estimado de viagem\n");

        System.out.print("Digite a distância (Km) entre as 2 cidades: ");
        distancia = input.nextInt();
        System.out.println();

        System.out.print("Digite a velocidade média (Km/h): ");
        velocidadeMedia = input.nextInt();
        System.out.println();

        double tempoHoras = (double) distancia / velocidadeMedia;
        int horas = (int) tempoHoras;
        int minutos = (int) ((tempoHoras - horas) * 60);

        System.out.println("\nTempo estimado: " + horas + " horas e " + minutos + " minutos\n");
        input.close();
    }
}
