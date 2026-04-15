package TourFirenze;

import Pizzeriaaaa.Cliente;

import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TourFirenzeLC extends TourFirenze{
    private Lock l = new ReentrantLock();
    private Condition devoAttendereFormazione = l.newCondition();
    private Condition possoIniziareGuida = l.newCondition();
    //private Condition possoFinireGuida = l.newCondition();
    private Condition possoIniziareTurista = l.newCondition();
    private Condition possoFinireTurista = l.newCondition();
    private LinkedList<Thread> codaFifo = new LinkedList<>();
    private boolean possoEntrare = true;
    private boolean giroFinito = false;
    private boolean possoIniziare = false;
    @Override
    protected void attendiFormazioneGruppo() throws InterruptedException {
        l.lock();
        try {
            while(!devoAttendereFormazione()){
                System.out.println("Devo attendere perchè ancora non ci sono le persone necessarie");
                devoAttendereFormazione.await();
            }
            System.out.println("AAAAAAAAAAAAAAA");
            System.out.println("Il gruppo si è formato, inizia il tour, permetto ad altri di entrare");
            possoIniziareTurista.signalAll();
            possoIniziareGuida.signal();
        }finally {
            l.unlock();
        }

    }

    private boolean devoAttendereFormazione() {
        return possoIniziare;
    }

    private final int minAttesa = 4;
    private final int maxAttesa = 5;
    private Random random = new Random();
    private final int minAttesaPausa = 1;
    private final int maxAttesaPausa = 2;
    @Override
    protected void visitaInizia() throws InterruptedException {
        l.lock();
        try {
            while(turistiAttuali < maxTuristi){
                possoIniziareGuida.await();
            }
            possoEntrare = false;
            possoIniziare = false;
            System.out.println("Guida parte 1");
            attendi(minAttesa,maxAttesa);
            System.out.println("Fine parte 1, pausa ");
            attendi(minAttesaPausa,maxAttesaPausa);
            System.out.println("Guida parte 2");
            attendi(minAttesa,maxAttesa);
            System.out.println("Fine giro");
            //possoFinireGuida.signal();
        }finally {
            l.unlock();
        }
    }


    private void attendi(int minAttesa, int maxAttesa) throws InterruptedException{
        TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+1)+minAttesa);
    }

    @Override
    protected void visitaFine() throws InterruptedException {
        l.lock();
        try {
            giroFinito = true;
            possoFinireTurista.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void turistaInizia() throws InterruptedException {
        l.lock();
        try {
            codaFifo.addLast(Thread.currentThread());
            while(!possoIniziare()){
                System.out.println("Non è il mio turno, oppure ci sono già 20 persone in giro "+codaFifo.getFirst().equals(Thread.currentThread())+", "+turistiAttuali);
                possoIniziareTurista.await();
            }
            System.out.println(possoIniziare);
            System.out.println("Entra "+codaFifo.removeFirst().getName());
            turistiAttuali++;
            if(turistiAttuali >= maxTuristi){
                possoIniziare = true;
                System.out.println("Sono arrivato al numero minimo, sveglio la guida");
                devoAttendereFormazione.signal();
            }
            TimeUnit.SECONDS.sleep(1);

        }finally {
            l.unlock();
        }
    }

    private boolean possoIniziare() {
        return codaFifo.getFirst().equals(Thread.currentThread()) && possoEntrare;
    }

    @Override
    protected void turistaFine() throws InterruptedException {
        l.lock();
        try {
            while(!giroFinito){
                possoFinireTurista.await();
            }
            turistiAttuali--;
            System.out.println("Esce una persona, ne rimangono "+turistiAttuali);
            if(turistiAttuali == 0){
                giroFinito = false;
                possoIniziare = true;
                possoIniziareTurista.signalAll();
            }
            possoFinireTurista.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        TourFirenze tf = new TourFirenzeLC();
        tf.test(100);
    }
}
