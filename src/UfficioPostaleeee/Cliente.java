package UfficioPostaleeee;

public class Cliente extends Thread{
    private UfficioPostale uf;
    private String operazione;

    public Cliente(UfficioPostale ufficioPostale, String s) {
        uf = ufficioPostale;
        operazione = s;
    }

    @Override
    public void run() {
        try {
            boolean ritiro = uf.ritiraTicket(operazione);
            if(!ritiro){
                System.out.println("Non sono più disponibili ticket per l'operazione "+operazione);
                return;
            }
            uf.attendiSportello(operazione);
        }catch (InterruptedException e){}
    }
}
