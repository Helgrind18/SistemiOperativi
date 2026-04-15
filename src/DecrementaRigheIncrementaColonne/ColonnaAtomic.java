package DecrementaRigheIncrementaColonne;

import java.util.concurrent.atomic.AtomicInteger;

public class ColonnaAtomic extends Thread{
    private AtomicInteger[][] matrice;
    private int indice_colonna;

    public ColonnaAtomic(AtomicInteger[][] matrice, int indice_colonna) {
        this.matrice = matrice;
        this.indice_colonna = indice_colonna;
    }

    public int getIndice_colonna() {
        return indice_colonna;
    }

    @Override
    public void run() {
        incrementaColonna(indice_colonna);
        System.out.println("Situazione della colonna "+indice_colonna +" dopo averla incrementata "+ stampaColonna());

    }

    private String stampaColonna() {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < matrice.length; i++) {
            for (int j = 0; j < matrice[i].length; j++) {
                if(j == indice_colonna){
                    s.append(matrice[i][j]);
                }
            }
        }
        return s.toString();
    }

    public void incrementaColonna(int index) {
        for (int i = 0; i < matrice[0].length; i++) {
            this.matrice[i][indice_colonna].addAndGet(1);
        }
    }
}
