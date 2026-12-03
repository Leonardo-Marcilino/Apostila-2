package exerciciosFacu.java2;

/*
Exercício 10 - método sem parâmetros
Nível: Muito simples

Crie o método exibirMensagem() que imprima “Java Básico”. Chame-o três vezes no main.

O QUE APRENDI NESTE EXERCÍCIO:

1 - Para chamar um método direto no main, sem criar objeto, ele precisa ser static.
*/
public class Ex10 {
    static void exibirMensagem(){
        System.out.println("Java Básico");
    }

    public static void main(String[] args){
        exibirMensagem();
        exibirMensagem();
        exibirMensagem();
    }
}
