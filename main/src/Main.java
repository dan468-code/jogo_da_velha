import java.util.Scanner;

public class Main {
    static void main() {
        JogoDaVelha jogo = new JogoDaVelha();
        Scanner scan = new Scanner(System.in);

        System.out.println("Jogador 1 = X");
        System.out.println("Jogador 2 = O");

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

            jogo.verificarJogada(linha, coluna, sinal);

            jogo.imprimeTabuleiro();

            if (jogo.verificarGanhador('X')){
                ganhou = true;
                System.out.println("Parabéns! Jogador 1 venceu!");
            } else if (jogo.verificarGanhador('O')){
                ganhou = true;
                System.out.println("Parabéns! Jogador 2 venceu!");
            } else if (jogo.jogada > 9){
                ganhou = true;
                System.out.println("Empate! Nenhum dos jogadores venceu...");
            }
        }


        scan.close();
    }

    /**
     * Solicita ao usuário um valor entre 1 e 3.
     * Repete a solicitação até que um valor válido seja informado.
     * Subtrai 1 do valor informado para convertê-lo em um índice (0, 1 ou 2).
     *
     * @param tipoValor descrição do valor solicitado ao usuário
     * @param scan Scanner utilizado para capturar a entrada do usuário
     * @return o índice correspondente ao valor informado (0, 1 ou 2)
     */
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
        valor--;
        return valor;
    }
}
