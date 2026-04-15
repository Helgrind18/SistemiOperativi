package Cassaa;

import java.util.LinkedList;

public abstract class Cassa {
    public abstract void svuotaCarrello(int n) throws InterruptedException;
    public abstract void scansiona()throws InterruptedException;
    public abstract void paga(int n)throws InterruptedException;
    public abstract void prossimoCliente()throws InterruptedException;


    protected LinkedList<Cliente> clientes = new LinkedList<>();
    protected final int numCasse = 3;
    protected int [] personeInFilaCassa = new int[numCasse];
    protected int [] incasso = new int[numCasse];

    protected void test(int numClienti) throws InterruptedException{
        for (int i = 0; i < numCasse; i++) {
            Cassiere c = new Cassiere(this,i);
            c.setDaemon(true);
            c.start();
        }
        for (int i = 0; i < numClienti; i++) {
            Cliente cl = new Cliente(this);
            clientes.addLast(cl);
            cl.start();
        }
        for(Cliente cl: clientes){
            cl.join();
        }
        System.out.println("L'incasso a fine giornata è "+somma(incasso));
    }

    private String somma(int[] incasso) {
        int s = 0;
        for (int i = 0; i < incasso.length; i++) {
            s += incasso[i];
        }
        return ""+s;
    }
}
