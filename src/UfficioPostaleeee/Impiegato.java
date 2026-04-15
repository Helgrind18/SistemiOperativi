package UfficioPostaleeee;

public class Impiegato extends Thread{
    private UfficioPostale uf;
    private String tipo;
    public Impiegato(UfficioPostale ufficioPostale, String s) {
        uf = ufficioPostale;
        tipo = s;
    }

    public String getTipo() {
        return tipo;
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
