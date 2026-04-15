package SaltoConLastaa;

import java.util.concurrent.TimeUnit;

public class Giudice extends Thread{
    private Salto s;
    private boolean succ;
    public Giudice(Salto salto) {
        s = salto;
    }

    @Override
    public void run() {
        try {
            while (true){
                succ = s.successivo();
                if(!succ){
                    System.out.println("I saltatori hanno effettuato tutti i salti, questa è la classifica");
                    stampaClassifica();
                    break;
                }
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }

    private void stampaClassifica() {
        int pos = s.NSALTATORI;
        for(Saltatore sal: s.classifica.keySet()){
            System.out.println(pos+ " Saltatore: "+sal.getNumMaglia()+" -> "+sal.getAltezza());
            pos--;
        }
    }
}
