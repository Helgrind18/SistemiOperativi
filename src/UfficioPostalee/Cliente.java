package UfficioPostalee;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private UfficioPostale uf;
    private String operazione;
    private Random random = new Random();
    public Cliente(UfficioPostale ufficioPostale, String opCliente){
        uf = ufficioPostale;
        operazione = opCliente;
    }

    public String getOperazione() {
        return operazione;
    }

    @Override
    public void run() {
        try {
            if(!uf.ritiraTicket(operazione)){
                System.out.println("Il cliente non può ritirare il ticket per l'operazione "+operazione+" perchè -> "+ uf.ticketOperazione);
                return;
            }
            uf.attendiSportello(operazione);
           //System.out.println("Il cliente esce");
        }catch (InterruptedException e){}
    }


}
