package CallCenterrrrr;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Operatore extends Thread {
    private CallCenter c;
    private int tipo;

    public Operatore(CallCenter callCenter, int i) {
        c = callCenter;
        tipo = i;
    }

    public int getTipo() {
        return tipo;
    }

    private int numPersoneServite;
    private final int maxPersoneServite = 15;

    private boolean eLibero = true;

    public void seteLibero(boolean eLibero) {
        this.eLibero = eLibero;
    }

    public boolean iseLibero() {
        return eLibero;
    }
    Random random = new Random();
    @Override
    public void run() {
        try {
            while (true) {
                if (numPersoneServite == maxPersoneServite) {
                    System.out.println("Pausa caffè per il cliente " + tipo);
                    numPersoneServite = 0;
                    TimeUnit.SECONDS.sleep(5);
                }
                c.fornisciAssistenza();
                System.out.println("L'operatore "+getTipo()+" può fornire finalmente assistenza al cliente ");
                TimeUnit.SECONDS.sleep(random.nextInt(10-1+1)+1);
                System.out.println("L'operatore "+getTipo()+" ha fornito finalmente assistenza al cliente ");
                c.prossimoCliente();
                numPersoneServite++;
            }
        } catch (InterruptedException e) {
        }
    }
}
