package Cassaa;

public class Cassiere extends Thread{
    private Cassa c;
    private int numCassa;
    public Cassiere(Cassa cassa, int numCassa){
        c = cassa;
        this.numCassa = numCassa;
    }

    public int getNumCassa() {
        return numCassa;
    }

    @Override
    public void run() {
        try {
            while(true){
                c.scansiona();
                c.prossimoCliente();
            }
        }catch (InterruptedException e){}
    }
}
