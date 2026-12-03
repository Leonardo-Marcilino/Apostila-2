package exerciciosFacu.java2;

/*
Exercício 02 - continue básico
Nível: Muito simples

Use for de 1 a 10 e não exiba o número 5.

O QUE APRENDI NESTE EXERCÍCIO:

1 - continue pula o resto daquela volta e vai para a próxima, sem sair do for.
*/
public class Ex02 {
    public static void main(String[] args){
        for(int contadora = 1; contadora <= 10; contadora++){
            if(contadora == 5){
                continue;
            }
            System.out.println(contadora);
        }
    }
}
