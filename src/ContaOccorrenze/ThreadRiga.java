package ContaOccorrenze;

public class ThreadRiga extends Thread{
    private int [] riga;
    private int x,y, cntX,cntY;
    public ThreadRiga(int[] riga, int x, int y) {
        this.x = x;
        this.y = y;
        this.riga = new int[riga.length];
        System.arraycopy(riga, 0, this.riga, 0, riga.length);
    }

    @Override
    public void run() {
        for (Integer val : riga){
            if(val == x){
                cntX++;
            }
            if(val == y){
                cntY++;
            }
        }

    }

    public int getCntX() throws InterruptedException {

        return cntX;
    }

    public int getCntY() throws InterruptedException {

        return cntY;
    }

    public int[] getRiga() throws InterruptedException {

        return riga;
    }

    public int getX() throws InterruptedException {

        return x;
    }

    public int getY() throws InterruptedException {
        return y;
    }
}
