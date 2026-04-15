package Snowboarderr;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class GaraLC extends Gara{
    private Lock l = new ReentrantLock();
    private Condition possoPartire = l.newCondition();
    private LinkedList<Snowboarder> codaFifo = new LinkedList<>();
    private Condition possoStampare = l.newCondition();
    private boolean partenza = false;
    private int numeroAttuale = 0;
    @Override
    protected void partenza(Snowboarder s) throws InterruptedException {
        l.lock();
        try {
            codaFifo.addLast(s);
            while(!possoPartire(s)){
                possoPartire.await();
            }
            partenza = false;
            codaFifo.removeFirst();
        }finally {
            l.unlock();
        }
    }

    private boolean possoPartire(Snowboarder s) {
        return partenza && numeroAttuale == s.getNumero();
    }


    private Random random = new Random();
    private Snowboarder precedente = null;
    private boolean chiamo = true;
    @Override
    protected int arrivo(Snowboarder s) throws InterruptedException {
        l.lock();
        try {
            s.setTempo(random.nextFloat(5)+1);
            precedente = s;
            classifica.put(s,s.getTempo());
            chiamo = true;
            numeroAttuale++;
            possoStampare.signal();
            return posizione(s);
        }finally {
            l.unlock();
        }
    }

    private int posizione(Snowboarder s) {
        int index = 0;
        for(Snowboarder sb:classifica.keySet()){
            if(sb.getNumero()==s.getNumero()){
                return index;
            }
            index++;
        }
        return index;
    }

    @Override
    protected boolean stampaEprossimo() throws InterruptedException {
        l.lock();
        try{
            while(!chiamo){
                possoStampare.await();
            }
            chiamo = false;
            if(precedente != null){
                System.out.println("L'ultimo ad essersi lanciato è stato "+precedente.getNumero()+" impiegando "+precedente.getTempo()+" in: "+posizione(precedente));
                if(precedente.getNumero()== N-1){
                    System.out.println("Tutti hanno fatto un tentativo, la classifica è questa ");
                    return false;
                }
            }
            System.out.println("C'è ancora gente che si deve lanciare ");
            partenza = true;
            possoPartire.signalAll();
            return true;
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void classificaFinale() {
        l.lock();
        try {
            for(Snowboarder s: classifica.keySet()){
                System.out.println("S: "+s.getNumero()+" --> "+classifica.get(s));
            }
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Gara g = new GaraLC();
        g.test();
    }
}
