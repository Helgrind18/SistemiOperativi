package PuntoDiSella;

public class ThreadRiga extends Thread{
    private int indice, valore;
    private int [] riga;

    public ThreadRiga(int[] riga) {
        this.riga = new int[riga.length];
        System.arraycopy(riga, 0, this.riga, 0, riga.length);
    }

    @Override
    public void run() {
        //questo metodo deve trovare il massimo nella riga i
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < riga.length; i++) {
            if(riga[i] > max){
                max = riga[i];
                indice = i;
            }
        }


    }

    public int getIndice() throws InterruptedException {
        this.join();
        return indice;
    }
    public int[] getRiga() throws InterruptedException {
        this.join();
        return riga;
    }

    public int getValore() throws InterruptedException {
        this.join();
        return riga[indice];
    }
}
