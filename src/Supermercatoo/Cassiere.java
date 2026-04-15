package Supermercatoo;

public class Cassiere extends Thread{
    private Cassa c;
    public Cassiere(Cassa cassa) {
        c = cassa;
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
