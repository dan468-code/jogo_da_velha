public class JogoDaVelha {
    char[][] tabuleiro = new char[3][3];
    int jogada = 1;

    /**
     * Valida uma jogada e, se possível, atualiza o tabuleiro.
     *
     * @param linha linha escolhida pelo jogador
     * @param coluna coluna escolhida pelo jogador
     * @param sinal símbolo utilizado pelo jogador (X ou O)
     * @return false se a posição estiver ocupada; true se a jogada for válida
     */
    boolean verificarJogada(int linha, int coluna, char sinal){
        if (tabuleiro[linha][coluna] == 'X' || tabuleiro[linha][coluna] == 'O'){
            return false;
        } else {
            tabuleiro[linha][coluna] = sinal;
            jogada++;
            return true;
        }
    }

    void imprimeTabuleiro(){ //Método para imprimir o tabuleiro no terminal
        for (int i = 0; i < tabuleiro.length; i++){
            for (int j = 0; j < tabuleiro[i].length; j++){
                System.out.print(tabuleiro[i][j] + " | ");
            }
            System.out.println();
        }
    }

    boolean vezJogador1(){ //Método para verificar a vez do jogador
        if (jogada % 2 == 1){
            return true;
        }
        return false;
    }

    boolean verificarGanhador(char sinal){ //Verifica condições de vitória
        if ((tabuleiro[0][0] == sinal && tabuleiro[0][1] == sinal && tabuleiro[0][2] == sinal) ||
                (tabuleiro[1][0] == sinal && tabuleiro[1][1] == sinal && tabuleiro[1][2] == sinal) ||
                (tabuleiro[2][0] == sinal && tabuleiro[2][1] == sinal && tabuleiro[2][2] == sinal) ||
                (tabuleiro[0][0] == sinal && tabuleiro[1][0] == sinal && tabuleiro[2][0] == sinal) ||
                (tabuleiro[0][1] == sinal && tabuleiro[1][1] == sinal && tabuleiro[2][1] == sinal) ||
                (tabuleiro[0][2] == sinal && tabuleiro[1][2] == sinal && tabuleiro[2][2] == sinal) ||
                (tabuleiro[0][0] == sinal && tabuleiro[1][1] == sinal && tabuleiro[2][2] == sinal) ||
                (tabuleiro[0][2] == sinal && tabuleiro[1][1] == sinal && tabuleiro[2][0] == sinal)){
            return true;
        } else {
            return false;
        }
    }
}
