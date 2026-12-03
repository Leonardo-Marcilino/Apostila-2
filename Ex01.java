package exerciciosFacu.java2;

/*
Exercício 01 - break básico
Nível: Muito simples

Use for para exibir números de 1 a 10, mas encerre a repetição quando o contador chegar a 6.

O QUE APRENDI NESTE EXERCÍCIO:

1 - break encerra o for na hora, mesmo que a condição do for ainda seja verdadeira.
*/
public class Ex01 {
    public static void main(String[] args){
        for(int contadora = 1; contadora <= 10; contadora++){
            if(contadora == 6){
                break;
            }
            System.out.println(contadora);
        }
    }
}
