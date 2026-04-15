package DecrementaRigheIncrementaColonne;

public class RigaNTS extends Thread {
    private int [][] matrice;
    private final int indice_riga;

    public RigaNTS(int indice_riga, int[][] matrice) {
        this.indice_riga = indice_riga;
        this.matrice = matrice;
    }

    @Override
    public void run() {
            decrementaRiga(this.indice_riga);
    }



    public void decrementaRiga(int index) {
        for (int j = 0; j < matrice.length; j++) {
            this.matrice[index][j] --;
        }
    }


}
