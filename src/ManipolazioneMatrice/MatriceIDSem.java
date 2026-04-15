package ManipolazioneMatrice;

import java.util.concurrent.Semaphore;


public class MatriceIDSem extends MatriceID {

    private Semaphore[][] matriceMutex;

    public MatriceIDSem(int[][] matrice) {
        super(matrice);
        matriceMutex = new Semaphore[matrice.length][matrice[0].length];
        //creiamo la matrice di semafori al fine di avere una matrice di tutti 1 all'inizio
        //verranno avviati prima i thread riga, i quali porteranno a 0 tutti i semafori, operano
        //quando vengono avviati i thread colonna, porteranno a -1 i semafori della matrice, quindi attendono che
        //i thread riga finiscano
        for (int i = 0; i < matrice.length; i++) {
            for (int j = 0; j < matrice[0].length; j++) {
                matriceMutex[i][j] = new Semaphore(1);
            }
        }
    }

    @Override
    public void decrementaRiga(int riga) throws InterruptedException {
        for (int j = 0; j < matriceMutex[riga].length; j++) {
            matriceMutex[riga][j].acquire();
            matrix[riga][j] -= 1;
            matriceMutex[riga][j].release();
        }
    }

    @Override
    public void incrementaColonna(int colonna) throws InterruptedException {
        for (int i = 0; i < matrix.length; i++) {
            matriceMutex[i][colonna].acquire();
            matrix[i][colonna] += 1;
            matriceMutex[i][colonna].release();
        }
    }
}
