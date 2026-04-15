package ManipolazioneMatrice;

public class RigaNTS extends Thread{
    private MatriceID matrix;
    private int riga,x;
    public RigaNTS(MatriceID matriceNTS, int i, int x) {
        this.matrix = matriceNTS;
        this.riga = i;
        this.x = x;
    }

    @Override
    public void run() {
        for (int i = 0; i < x; i++) {
            try {
                matrix.decrementaRiga(riga);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        //System.out.println(matrix);
    }
}
