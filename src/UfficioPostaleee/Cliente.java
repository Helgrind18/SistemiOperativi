package UfficioPostaleee;

import java.util.Random;

public class Cliente extends Thread{
    private UfficioPostale uf;
    private String op;
    public Cliente(UfficioPostale ufficioPostale, String operazioneCliente) {
        uf = ufficioPostale;
        op = operazioneCliente;
    }
    @Override
    public void run() {
        try{
            boolean possoRitirare = uf.ritiraTicket(op);
            if(!possoRitirare){
                System.out.println("Il cliente non può ritirare dalla macchinetta perchè "+uf.operazioneTicket.get(op));
                return;
            }
            uf.attendiSportello(op);
        }catch(InterruptedException e){}
    }
}
