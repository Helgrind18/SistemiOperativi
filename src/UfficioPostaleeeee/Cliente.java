package UfficioPostaleeeee;

public class Cliente extends Thread{
    private UfficioPostale uf;
    private String op;
    public Cliente(UfficioPostale ufficioPostale, String o) {
        uf = ufficioPostale;
        op = o;
    }

    @Override
    public void run() {
        try {
            if(!uf.ritiraTicket(op)){
                //System.out.println("Sono finiti i ticket dell'operazione "+op);
                return;
            }
            uf.attendiSportello(op);
        }catch (InterruptedException e){}
    }
}
