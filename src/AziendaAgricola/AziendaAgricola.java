package AziendaAgricola;

import java.util.LinkedList;

public abstract class AziendaAgricola {
    /*ogni cliente che arriva in azienda effettua le seguenti operazioni
    * 1) decide quanti sacchi di terriccio acquistare (un numero random compreso fra 1 e 10)
    * Si presenta in cassa e paga i sacchetti
    * va in magazzina e ritira i sacchetti da spostare in auto. ogni cliente ritira i sacchi di terriccio uno alla volta,
    * spendendo 1 minuti per ogni spostamento*/

    /*i sacchi di terriccio presenti in magazzino non sono illimitati, inizialmente sono presenti 200 sacchi di terriccio.
    * Ogni volta che i sacchi si esauriscono un addetto magazziniere li riporta al loro valore iniziale, impiegando 10 secondi
    * Possono formarsi delle code, si usa la politica FIFO*/

    protected int numeroSacchettiIniziali;
    protected int incasso;
    protected int numeroSacchettiRitirati = 0;
    protected int numeroSacchettiInMagazzino;
    protected LinkedList<Cliente> clienti = new LinkedList<>();
    public AziendaAgricola(int numeroSacchetti) {
        this.numeroSacchettiIniziali = numeroSacchetti;
        numeroSacchettiInMagazzino = numeroSacchetti;
    }

    public abstract void paga(int numSacchi) throws InterruptedException;
    public abstract void ritira() throws InterruptedException;
    public abstract void carica() throws InterruptedException;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append("Numero sacchi in magazzino "+numeroSacchettiIniziali+"\n");
        for (Cliente c: clienti){
            sb.append(c.toString()+"\n");
        }
        return sb.toString();
    }

    public int getIncasso() {
        return incasso;
    }

    public void test(int numeroClienti) throws InterruptedException {
        Magazziniere m = new Magazziniere(this);
        m.setDaemon(true);
        m.start();
        for (int i = 0; i < numeroClienti; i++) {
            Cliente c = new Cliente(i,this);
            clienti.add(c);
            c.start();
        }
        for (Cliente c : clienti){
            c.join();
        }
        System.out.println("Incasso totale = "+getIncasso()+"\n numero sacchetti ritirati = "+numeroSacchettiRitirati);
    }
}
