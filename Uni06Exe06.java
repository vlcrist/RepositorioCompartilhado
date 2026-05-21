/*

__ Enunciado:

Faça um programa que leia um valor N inteiro. Com base neste valor, crie um vetor do tipo real. 
Em seguida, solicite ao usuário informar essa quantidade N de valores reais para popular o vetor. 
Após ter preenchido o vetor, solicite que o usuário informe um outro valor real. 
Informe para o usuário se este valor informado se encontra cadastrado no vetor.

__ Análise: OK

__ Gorduras: Faça um programa que

__ Entradas:

ler(numeroIndices)

double vetorReais[] = new double[numeroIndices];

__ Processos:

para i < vetorReais.length {
    ler(vetorReais[i])
}

*/

import java.util.Scanner;

public class Uni06Exe06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Insira a quantidade de indíces do vetor:");
        
        // Definir o número de indíces do vetor
        int numeroIndices = sc.nextInt();

        // Vetor definido
        double vetorReais[] = new double[numeroIndices];

        // Laço para adicionar todos os valores:
        for (int i = 0; i < vetorReais.length; i++) {
            System.out.println("Insira o valor real ao vetor:");
            vetorReais[i] = sc.nextDouble();
        }


        


        sc.close();
    }

}