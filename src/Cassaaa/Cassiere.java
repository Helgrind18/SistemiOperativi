package Cassaaa;

public class Cassiere extends Thread{
    private Cassa c;
    private final int numero;
    public Cassiere(Cassa cassa, int i) {
        c = cassa;
        numero = i;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public void run() {
        try {
            while (true){
                c.scansiona();
                c.prossimoCliente();
            }
        }catch (InterruptedException e){}
    }
}
