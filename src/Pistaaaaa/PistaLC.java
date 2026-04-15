package Pistaaaaa;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PistaLC extends Pista{
    private Lock l = new ReentrantLock();
    private Condition possoNoleggiare = l.newCondition();
    private List<Thread> codaNoleggi = new LinkedList<>();
    private Condition possoEntrare = l.newCondition();
    private final int k = 4;
    private int [] kartNellePiste = new int[k];
    private List<Thread> []codaEntrata = new LinkedList[k];

    public PistaLC() {
        for (int i = 0; i < codaEntrata.length; i++) {
            codaEntrata[i] = new LinkedList<>();
        }
    }

    @Override
    protected void noleggia() throws InterruptedException {
        l.lock();
        try {
            codaNoleggi.addLast(Thread.currentThread());
            Pilota p = (Pilota) Thread.currentThread();
            while(!possoNoleggiare(p.getEta())){
                possoNoleggiare.await();
            }
            codaNoleggi.removeFirst();
            System.out.println("Un pilota di età "+p.getEta()+" ha noleggiato "+ Arrays.toString(kartAttuali));
            if(p.getEta() < 18){
                kartAttuali[0]--;
                return;
            }
            if(p.getEta() >= 18){
                kartAttuali[1]--;
                return;
            }
            possoNoleggiare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoNoleggiare(int eta) {
        if(eta < 18){
            return kartAttuali[0] > 0 && codaNoleggi.getFirst().equals(Thread.currentThread());
        }
        return kartAttuali[1] > 0 && codaNoleggi.getFirst().equals(Thread.currentThread());
    }

    private Random random = new Random();
    private final int minGiri = 3;
    private final int maxGiri = 10;

    @Override
    protected int entraInPista() throws InterruptedException {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            p.setPista(scgliPista());
            codaEntrata[p.getPista()].addLast(Thread.currentThread());
            while(!possoEntrare()){
                possoEntrare.await();
            }
            codaEntrata[p.getPista()].removeFirst();
            kartNellePiste[p.getPista()]++;
            possoEntrare.signalAll();
            return random.nextInt(maxGiri-minGiri+1)+minGiri;
        }finally {
            l.unlock();
        }
    }

    private int scgliPista() {
        int index = -1;
        for (int i = 0; i < kartNellePiste.length; i++) {
            if(kartNellePiste[i] < M){
                return i;
            }
        }
        //altrimenti trovo il minimo
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < kartNellePiste.length; i++) {
            if(kartNellePiste[i] < min){
                min = kartNellePiste[i];
                index = i;
            }
        }
        return index;
    }

    private boolean possoEntrare() {
        Pilota p = (Pilota) Thread.currentThread();
        return kartNellePiste[p.getPista()] < M && codaEntrata[p.getPista()].getFirst().equals(Thread.currentThread());
    }

    @Override
    protected void lasciaPista() {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            kartNellePiste[p.getPista()]--;
            possoEntrare.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void riconsegna() {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            if(p.getEta() < 18){
                kartAttuali[0]++;
            }
            else {
                kartAttuali[1]++;
            }
            possoNoleggiare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Pista p = new PistaLC();
        p.test(15,25);
    }
}
