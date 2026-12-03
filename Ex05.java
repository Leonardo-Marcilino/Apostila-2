package exerciciosFacu.java2;

/*
Exercício 05 - último elemento do array
Nível: Muito simples

Crie um array String com quatro nomes e exiba o último usando length - 1.

O QUE APRENDI NESTE EXERCÍCIO:

1 - O array começa no índice 0, então a última posição é sempre length - 1.
*/
public class Ex05 {
    public static void main(String[] args){
        String nomes[] = {"Ana", "Bruno", "Carla", "Diego"};

        System.out.println("Último nome: " + nomes[nomes.length - 1]);
    }
}
