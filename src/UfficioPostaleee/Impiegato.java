package UfficioPostaleee;

public class Impiegato extends Thread{
    private UfficioPostale uf;
    private String operazione;
    public Impiegato(UfficioPostale ufficioPostale, String s) {
        uf = ufficioPostale;
        operazione = s;
    }

    public String getOperazione() {
        return operazione;
    }

    @Override
    public void run() {
        try {
            while(true){
                uf.prossimoCliente();
                uf.eseguiOperazione();
            }
        }catch (InterruptedException e){}
    }
}
