package IlSemaforo;

import java.util.LinkedList;
import java.util.Random;

public abstract class IlSemaforo {
    public abstract void ordinaCocktail(int tipo) throws InterruptedException;
    public abstract void preparaCocktail() throws InterruptedException;
    public abstract void beviEpaga(int tipo) throws InterruptedException;
    public abstract void chiudiBar() throws InterruptedException;

    private LinkedList<Cliente> clienti = new LinkedList<>();
    protected final int [] prezzo = {6,8};
    protected int [] ordinazioni = {0,0};
    protected int incasso = 0;
    protected final int numClienti = 5;
    protected int clientiAttuali = 0;

    public void test(int numClienti) throws InterruptedException{
        Barman b = new Barman(this);
        b.setDaemon(true);
        b.start();
        for (int i = 0; i < numClienti; i++) {
            int tipo = new Random().nextInt(2); // 0 = tipo normale , 1 = tipo speciale
            Cliente c = new Cliente(this,tipo);
            clienti.addLast(c);
            c.start();
        }
       for(Cliente c: clienti){
            c.join();
        }
        b.join();
        System.out.println("Il Semaforo,incasso = "+incasso);
    }
}
