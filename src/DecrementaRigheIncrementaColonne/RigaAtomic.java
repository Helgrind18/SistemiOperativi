package DecrementaRigheIncrementaColonne;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class RigaAtomic extends Thread{
    private AtomicInteger[][] matrice;
    private final int indice_riga;

    public RigaAtomic(int indice_riga, AtomicInteger[][] matrice) {
        this.indice_riga = indice_riga;
        this.matrice = matrice;
    }

    @Override
    public void run() {
        decrementaRiga(this.indice_riga);
        System.out.println("Situazione della riga "+indice_riga+" dopo averla decrementata "+ Arrays.toString(matrice[indice_riga]));

    }



    public void decrementaRiga(int index) {
        for (int j = 0; j < matrice.length; j++) {
            this.matrice[index][j].addAndGet(-1);
        }
    }

}
