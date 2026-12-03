package exerciciosFacu.java2;

/*
Exercício 04 - primeiro elemento do array
Nível: Muito simples

Crie um array int com cinco valores e exiba apenas o primeiro elemento.

O QUE APRENDI NESTE EXERCÍCIO:

1 - Dá para criar o array já com os valores usando chaves: int valores[] = {10, 20, 30};
    Assim não precisa do new int[5].
*/
public class Ex04 {
    public static void main(String[] args){
        int valores[] = {10, 20, 30, 40, 50};

        System.out.println("Primeiro elemento: " + valores[0]);
    }
}
