package exerciciosFacu.java2;

/*
Exercício 03 - ignorando múltiplos
Nível: Muito simples

Exiba de 1 a 20, ignorando com continue todos os múltiplos de 4.
*/
public class Ex03 {
    public static void main(String[] args){
        for(int contadora = 1; contadora <= 20; contadora++){
            if(contadora % 4 == 0){
                continue;
            }
            System.out.println(contadora);
        }
    }
}
