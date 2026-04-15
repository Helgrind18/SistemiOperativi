package UfficioPostaleeeeee;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Impiegato extends Thread{
    private UfficioPostale uf;
    private String op;
    public Impiegato(UfficioPostale ufficioPostale, String s) {
        uf = ufficioPostale;
        op = s;
    }

    public String getOp() {
        return op;
    }

    @Override
    public void run() {
        try {
            while (true){
                uf.prossimoCliente();
                uf.eseguiOperazione();
                attendi(op);
            }
        }catch (InterruptedException e){}
    }

    private Random random = new Random();
    private int [] attesa = {1,1,1};
    private void attendi(String op) throws InterruptedException{
        TimeUnit.MILLISECONDS.sleep(uf.getIndex(op));
    }
}
