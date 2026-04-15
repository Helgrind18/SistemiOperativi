package ManipolazioneMatrice;

public class ColonnaNTS extends Thread {
    private final int colonna;
    private  MatriceID matrix;
    private int x;

    public ColonnaNTS(MatriceID matriceNTS, int j, int x) {

        this.matrix = matriceNTS;
        this.colonna = j;
        this.x = x;
    }

    @Override
    public void run() {
        for (int i = 0; i < x; i++) {
            try {
                matrix.incrementaColonna(colonna);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        //System.out.println(matrix);

    }
}
