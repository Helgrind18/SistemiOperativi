package UfficioPostalee;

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

            }
        }catch (InterruptedException e){}

    }
}
