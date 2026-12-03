package exerciciosFacu.java2;

/*
Exercício 06 - alterando posição
Nível: Muito simples

Crie um array {10, 20, 30}. Altere a segunda posição para 99 e exiba o array com for-each.
*/
public class Ex06 {
    public static void main(String[] args){
        int valores[] = {10, 20, 30};

        valores[1] = 99;

        for(int valor : valores){
            System.out.println(valor);
        }
    }
}
