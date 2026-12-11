import java.util.Scanner;

public class Main {
    static void main() {
        JogoDaVelha jogo = new JogoDaVelha();
        Scanner scan = new Scanner(System.in);

        boolean ganhou = false; //Flag para while loop
        int linha = 0, coluna = 0;
        char sinal;

        while(!ganhou){
            if (jogo.vezJogador1()){
                System.out.println("Vez do jogador 1. Escolha linha e coluna (1-3)");
                sinal = 'X';
            } else {
                System.out.println("Vez do jogador 2. Escolha linha e coluna (1-3)");
                sinal = 'O';
            }

            linha = valor("linha", scan);
            coluna = valor("coluna", scan);
        }


        scan.close();
    }

    static int valor(String tipoValor, Scanner scan){
        int valor = 0;
        boolean valorValido = false;
        while(!valorValido){
            System.out.println("Selecione a " + tipoValor + "(1, 2 ou 3)");
            valor = scan.nextInt();
            if (valor >= 1 && valor <= 3) {
                valorValido = true;
            } else {
                System.out.println("Valor inválido. Tente novamente");
            }
        }
        return valor;
    }
}
