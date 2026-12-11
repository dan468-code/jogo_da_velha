public class JogoDaVelha {
    char[][] tabuleiro = new char[3][3];

    void imprimeTabuleiro(){
        for (int i = 0; i < tabuleiro.length; i++){
            for (int j = 0; j < tabuleiro[i].length; j++){
                System.out.print(tabuleiro[i][j] + " | ");
            }
            System.out.println();
        }
    }
}
