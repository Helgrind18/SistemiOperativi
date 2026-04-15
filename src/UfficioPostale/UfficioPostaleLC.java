package UfficioPostale;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UfficioPostaleLC extends UfficioPostale{
    private Lock l = new ReentrantLock();
    private LinkedList<Thread>[] code = new LinkedList[numeroFile];
    public UfficioPostaleLC(){
        for (int i = 0; i < code.length; i++) {
            code[i] =   new LinkedList<>();
            servire[i] = false;
        }
    }
    private boolean [] servire = new boolean[numeroFile];
    private LinkedList<Thread> codaAttesa = new LinkedList<>();
    private Condition possoRitirare = l.newCondition(); // posso ritirare se e solo se: ci sono ancora ticket per la mia operazione e sono il primo della coda (FIFO)
    private Condition possoServire = l.newCondition(); // quand'è che posso servire? se ci sia almeno un cliente nella coda d'attesa
    private Condition devoAttendere = l.newCondition(); // il cliente deve attendere fintanto che non è il suo turno, ovvero finchè non è il primo della lista
    private Condition devoServire = l.newCondition();
    @Override
    public boolean ritiraTicket(String operazione) throws InterruptedException {
        l.lock();
        try {
            int index = super.operazioni.indexOf(operazione);
            if(super.ticketRimanenti[index] == 0) {
                System.out.println("ritiraTicket\n il cliente "+Thread.currentThread()+" con codice "+operazione+" NON può prendere il biglietto perchè non sono più disponibili per la sua operazione "+operazione+" " +Arrays.toString(super.ticketRimanenti));
                return false;
            }
            codaAttesa.add(Thread.currentThread());
            System.out.println("ritiraTicket\n il cliente "+Thread.currentThread()+" con codice "+operazione+" è arrivato e può prendere il biglietto "+codaAttesa);
            while(!ritiro()){
                possoRitirare.await();
            }
            //altrimenti l'utente può ritirare
            ticketRimanenti[index] -- ;
            code[index].addLast(Thread.currentThread()); // aggiungiamo il thread corrente in coda alla fila i esima per l'esecuzione della sua operazione
            System.out.println("ritiraTicket\nHo rimosso "+codaAttesa.getFirst());
            codaAttesa.removeFirst();
            System.out.println("ritiraTicket\n code["+index+"] "+code[index]+" codaAttesa = "+codaAttesa+" ticketRimanenti["+index+"] = "+ticketRimanenti[index]);
            devoAttendere.signalAll();
        }finally {
            l.unlock();
        }
        return true;
    }

    private boolean ritiro() {
        return codaAttesa.isEmpty() || codaAttesa.getFirst().equals(Thread.currentThread());
    }

    @Override
    public void attendiSportello(String operazione) throws InterruptedException {
        l.lock();
        try {
            int index = super.operazioni.indexOf(operazione);
            while(!mioTurno(index)){
                System.out.println("attendiSportello\n non è ancora il turno del cliente "+Thread.currentThread() +" con codice "+operazione+" perchè la coda è "+code[index]);
                devoAttendere.await();
            }
            //altrimenti è il turno del cliente corrente
            System.out.println("attendiSportello\n è il turno del cliente "+Thread.currentThread()+" con codice "+operazione+" perchè "+code[index]);
            possoServire.signalAll();
            servire[index] = true;
        }finally {
            l.unlock();
        }
    }

    private boolean mioTurno(int index) {
        return code[index].isEmpty() || code[index].getFirst().equals(Thread.currentThread());
    }

    @Override
    public void prossimoCliente(String operazione) throws InterruptedException {
        l.lock();
        try {
            int index = super.operazioni.indexOf(operazione);
            while(nonPossoServire(index)){
                System.out.println("prossimoCliente\n l'impiegato "+Thread.currentThread()+" con codice "+operazione+" non deve servire nessuno perchè "+code[index]);
                possoServire.await();
            }
            //altrimenti l'impiegato deve servire almeno un cliente
            System.out.println("prossimoCliente\n l'impiegato "+Thread.currentThread()+" con codice "+operazione+" DEVE servire qualcuno perchè "+code[index]);
            possoRitirare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean nonPossoServire(int index) {
        return code[index].isEmpty();
    }

    @Override
    public void eseguiOperazione(String operazione) throws InterruptedException {
        l.lock();
        try {
            int index = super.operazioni.indexOf(operazione);
            while(!devoServire(index)){
                System.out.println("eseguiOperazione\n l'impiegato "+Thread.currentThread()+" con codice "+operazione+" non deve servire nessuno perchè "+code[index]);
                possoServire.await();
            }
            //altrimenti l'impiegato deve servire almeno un cliente
            System.out.println("eseguiOperazione\n l'impiegato "+Thread.currentThread()+" con codice "+operazione+" DEVE servire qualcuno perchè "+code[index]);
            code[index].removeFirst();
            devoAttendere.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean devoServire(int index) {
        return servire[index];
    }

    public static void main(String[] args) throws InterruptedException{
        UfficioPostale uf = new UfficioPostaleLC();
        uf.test(200);
    }
}
