package CatenaDiMontaggio;

import java.util.LinkedList;

public abstract class CatenaDiMontaggio {
    public abstract void richiediProduzione(int pezziSx, int pezziDx) throws InterruptedException;

    public abstract void produci(int tipo) throws InterruptedException;

    public abstract void assembla() throws InterruptedException;

    private LinkedList<Produttore> produttori = new LinkedList<>();
    protected LinkedList<int[]> elementiDaProdurre = new LinkedList<>();

    public void test(int tipoSx, int tipoDx) throws InterruptedException {
        Assemblatore a = new Assemblatore(this);
        a.setDaemon(true);
        a.start();
        elementiDaProdurre.addLast(new int[]{2, 4});
        elementiDaProdurre.addLast(new int[]{4, 3});
        elementiDaProdurre.addLast(new int[]{5, 6});
        for (int i = 0; i < tipoSx; i++) {
            Produttore p = new Produttore(this, 0); // produttore di tipo 0
            produttori.addLast(p);
            p.start();
        }
        for (int i = 0; i < tipoDx; i++) {
            Produttore p = new Produttore(this, 1); // produttore di tipo 0
            produttori.addLast(p);
            p.start();
        }
        for (Produttore p : produttori) {
            p.join();
        }
    }
}
