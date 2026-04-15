package DecrementaRigheIncrementaColonne;

public class ColonnaNTS extends Thread {
    private int[][] matrice;
    private int indice_colonna;

    public ColonnaNTS(int[][] matrice, int indice_colonna) {
        this.matrice = matrice;
        this.indice_colonna = indice_colonna;
    }

    public int getIndice_colonna() {
        return indice_colonna;
    }

    @Override
    public void run() {
        incrementaColonna(indice_colonna);

    }

    public void incrementaColonna(int index) {
        for (int i = 0; i < matrice[0].length; i++) {
            this.matrice[i][indice_colonna]++;
        }
    }
}
