package exerciciosFacu.java2;

/*
Exercício 08 - for tradicional com array
Nível: Muito simples

Percorra um array de cinco notas exibindo índice e valor de cada posição.
*/
public class Ex08 {
    public static void main(String[] args){
        float notas[] = {7.5f, 8.0f, 6.5f, 9.0f, 10.0f};

        for(int contadora = 0; contadora < notas.length; contadora++){
            System.out.println("Índice " + contadora + ": " + notas[contadora]);
        }
    }
}
