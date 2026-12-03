package exerciciosFacu.java2;

/*
Exercício 09 - for-each
Nível: Muito simples

Crie um array de quatro produtos e exiba cada nome usando for-each.
*/
public class Ex09 {
    public static void main(String[] args){
        String produtos[] = {"Arroz", "Feijão", "Macarrão", "Café"};

        for(String produto : produtos){
            System.out.println(produto);
        }
    }
}
