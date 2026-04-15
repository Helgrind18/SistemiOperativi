package CallCenterrrrrr;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private CallCenter c;
    public Cliente(CallCenter callCenter) {
        c = callCenter;
    }
    private int operatoreAssociato;

    public int getOperatoreAssociato() {
        return operatoreAssociato;
    }

    public void setOperatoreAssociato(int operatoreAssociato) {
        this.operatoreAssociato = operatoreAssociato;
    }
    private Random random = new Random();
    private final int minAttesa = 2;
    private final int maxAttesa = 6;
    @Override
    public void run() {
        try {
            c.richiediAssistenza();
            System.out.println("Il cliente associato all'operatore "+operatoreAssociato+" implementa la soluzione proposta");
            TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
            System.out.println("Il cliente associato all'operatore "+operatoreAssociato+" termina la chiamata ed esce");
            c.terminaChiamata();
        }catch (InterruptedException e){}
    }
}
