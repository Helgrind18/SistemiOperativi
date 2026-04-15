package UfficioPostaleee;

import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UfficioPostaleLC extends UfficioPostale {
    private Lock l = new ReentrantLock();
    private Condition possoRitirare = l.newCondition();
    private LinkedList<Thread> codaFuori = new LinkedList<>(); // questa coda serve a gestire l'ordine Fifo al di fuori dell'ufficio: ogni persona arriva e cerca di ritirare un ticket
    private Condition [] devoAttendere = new Condition[operazione.length()]; // creo un array di condition sulle quali ogni cliente dell'operazione "operazione" si deve fermare qualora non fosse il suo turno
    private Condition [] prossimoCliente = new Condition[operazione.length()]; // creo un array di condition sulle quali ogni Cassiere si sospende fintato che non può chiamare un altro cliente
    private Condition [] eseguoOperazione = new Condition[operazione.length()]; // creo un array di condition sulle quali ogni Cassiere si sospende fintanto che non può eseguire un operazione
    private boolean [] possoEseguireOperazione = {false, false,false};
    private int [] tempiAttesa = {1,2,3}; // definisco in maniera statica i tempi di attesa per ogni tipo di operazione, mi conviene in quanto col metodo getIndex() posso accedere rapidamente a quel tempo senza calcolarlo ogni volta

    public UfficioPostaleLC(){
        for (int i = 0; i < operazione.length(); i++) {
            devoAttendere[i] = l.newCondition();
            prossimoCliente[i] = l.newCondition();
            eseguoOperazione[i] = l.newCondition();
        }
    }
    @Override
    protected boolean ritiraTicket(String operazione) throws InterruptedException {
        l.lock();
        try {
            codaFuori.addLast(Thread.currentThread()); // devo gestire Fifo quindi aggiungo per ultimo il cliente che arriva, quando poi sarà il suo turno si sveglierà
            while(!possoRitirare()){
                possoRitirare.await(); // questo serve per far addormentare il cliente in attesa di poter prendere il ticket
            }
            //se sono qua significa che io sia il primo della coda, allora vedo se posso effettivamente ritirare un ticket
            Thread clienteCorrente = codaFuori.removeFirst(); // rimuovo chi ha preso il ticket
            if(super.operazioneTicket.get(operazione) == 0){
                return false; // non ci sono più ticket per l'operazione del cliente
            }
            // se sono qua significa che io abbia almeno un ticket per l'operazione, allora lo prelevo
            super.operazioneTicket.put(operazione,super.operazioneTicket.get(operazione)-1);
            //se sono il primo della coda allora lo segnalo all'impiegato che sta attendendo
            LinkedList<Thread> codaImpiegato = super.code.get(operazione);
            codaImpiegato.addLast(clienteCorrente); // lo aggiungo alla coda dell'impiegato
            code.put(operazione,codaImpiegato); // segnalo il cambiamento alla mappa
            int index = getIndex(operazione); // con questo metodo prendo l'indice della coda alla quale il cliente debba accedere
            possoRitirare.signalAll(); // sveglio tutte le persone in attesa di prelevare un ticket
            devoAttendere[index].signalAll(); // sveglio chi stava attendendo in coda davanti l'impiegato, magari è il suo turno
            return true;
        }finally {
            l.unlock();
        }
    }

    private int getIndex(String operazione) {
        for (int i = 0; i < super.operazione.length(); i++) {
            if(operazione.equals(""+super.operazione.charAt(i))){
                return i;
            }
        }
        return -1;
    }

    private boolean possoRitirare() {
        return codaFuori.getFirst().equals(Thread.currentThread()); // se sono il primo allora ritiro
    }

    @Override
    protected void attendiSportello(String operazione) throws InterruptedException {
        l.lock();
        try {
            int index = getIndex(operazione);
            System.out.println("È il mio turno? "+operazione+" --> "+code.get(operazione).getFirst().getName()+" "+Thread.currentThread().getName());
            while(!eIlMioTurno(operazione)){
                devoAttendere[index].await();
            }
            LinkedList<Thread> codaImpiegato = super.code.get(operazione);
            System.out.println("codaImpiegato "+operazione+" = "+codaImpiegato);
            prossimoCliente[index].signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean eIlMioTurno(String operazione) {
        return code.get(operazione).getFirst().equals(Thread.currentThread()); // è il mio turno quando sono il primo della mia coda
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            Impiegato im = (Impiegato) Thread.currentThread();
            int index = getIndex(im.getOperazione());
            System.out.println("Posso chiamare un cliente? "+im.getOperazione()+" --> "+code.get(operazione));
            while(!possoChiamareCliente(im.getOperazione())){
                prossimoCliente[index].await();
            }
            //se sono qua significa che ci sia almeno un cliente per quella coda, lo servo

            possoEseguireOperazione[index] = true;
            eseguoOperazione[index].signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoChiamareCliente(String operazione) {
        // quando posso chiamare un cliente? quando effettivamente nella mia coda ci sia qualcuno
        return code.get(operazione).isEmpty();
    }

    @Override
    protected void eseguiOperazione() throws InterruptedException {
        l.lock();
        try {
            Impiegato im = (Impiegato) Thread.currentThread();
            int index = getIndex(im.getOperazione());
            System.out.println("Posso eseguire un'operazione? "+index+" --> "+possoEseguireOperazione[index]);
            while(!possoEseguireOperazione[index]){
                eseguoOperazione[index].await();
            }
            //se sono qua il cliente può essere servito
           // attendi(tempiAttesa[index]);
            possoEseguireOperazione[index] = false; // perchè così facendo evito di alternare sequenze sbagliate
            LinkedList<Thread> codaImpiegato = super.code.get(im.getOperazione());
            codaImpiegato.removeFirst();
            super.code.put(im.getOperazione(),codaImpiegato);
            //se sono qua significa che io abbia servito effettivamente il cliente, allora lo segnalo ai clienti in coda
            prossimoCliente[index].signal();
        }finally {
            l.unlock();
        }
    }
    private void attendi(int index) throws InterruptedException{
        TimeUnit.SECONDS.sleep(tempiAttesa[index]);
    }

    public static void main(String[] args) throws InterruptedException{
        UfficioPostale uf = new UfficioPostaleLC();
        uf.test(200,3);
    }
}
