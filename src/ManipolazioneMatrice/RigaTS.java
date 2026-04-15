package ManipolazioneMatrice;

public class RigaTS extends Thread{
    private MatriceID matrix;
    private int riga,ripetizioni;
    public RigaTS(MatriceID matrix, int i, int x) {
        this.matrix = matrix;
        this.riga = i;
        this.ripetizioni = x;
    }

    @Override
    public void run() {
        for (int i = 0; i < ripetizioni; i++) {
            try {
                matrix.decrementaRiga(riga);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
