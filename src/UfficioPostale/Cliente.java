package UfficioPostale;

public class Cliente extends Thread{
    private UfficioPostale uf;
    private String op;
    public Cliente(UfficioPostale ufficioPostale, String operazione) {
        uf = ufficioPostale;
        op = operazione;
    }

    @Override
    public void run() {
        try {
            if (!uf.ritiraTicket(op)) {
                System.out.println("Il cliente " + Thread.currentThread() + " non può entrare perchè non ci sono più ticket per l'operazione " + op);
                return;
            }
            //altrimenti può prendere il biglietto
            uf.attendiSportello(op); // attende il proprio turno allo sportello per essere servito da un impiegato
            System.out.println("Il cliente " + Thread.currentThread() + " ha lasciato l'ufficio");
        }catch (InterruptedException e){}

    }
}
