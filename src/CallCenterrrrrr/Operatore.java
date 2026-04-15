package CallCenterrrrrr;


import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Operatore extends Thread{
    protected CallCenter c;
    protected final int numero;
    public Operatore(CallCenter callCenter, int i) {
        c = callCenter;
        numero = i;
    }

    public int getNumero() {
        return numero;
    }
    private int personeServite = 0;
    private Random random = new Random();
    private final int minAttesa = 1;
    private final int maxAttesa = 10;
    @Override
    public void run() {
        try {
            while(true){
                if(personeServite == 5){
                    System.out.println("Coffe break per "+numero);
                    TimeUnit.SECONDS.sleep(5);
                    personeServite = 0;
                }
                c.fornisciAssistenza();
                TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
                c.prossimoCliente();
                personeServite++;
            }
        }catch (InterruptedException e){}
    }
}
