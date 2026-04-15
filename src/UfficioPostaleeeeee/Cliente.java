package UfficioPostaleeeeee;

public class Cliente extends Thread{
    private UfficioPostale uf;
    private String op;
    public Cliente(UfficioPostale ufficioPostale, String op) {
        uf = ufficioPostale;
        this.op = op;
    }

    public String getOp() {
        return op;
    }

    @Override
    public void run() {
        try {
            boolean ritiro = uf.ritiraTicket(op);
            if(!ritiro){
                System.out.println("Non sono più disponibili ticket per l'operazione "+op);
                return;
            }
            uf.attendiSportello(op);
        }catch (InterruptedException e){}
    }
}
