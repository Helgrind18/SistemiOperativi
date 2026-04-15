package Snowboarderr;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class GaraSem extends Gara{
    private Semaphore [] possoPartire = new Semaphore[N];
    private Semaphore possoStampare = new Semaphore(1);
    private Semaphore mutex = new Semaphore(1);

    public GaraSem() {
        for (int i = 0; i < N; i++) {
            possoPartire[i] = new Semaphore(0);
        }
    }

    @Override
    protected void partenza(Snowboarder s) throws InterruptedException {
        possoPartire[s.getNumero()].acquire();
        System.out.println("Si lancia "+s.getNumero());

    }
    private Random random = new Random();
    private final int min = 1;
    private final int max = 5;
    private int index = 0;
    private Snowboarder precedente = null;
    @Override
    protected int arrivo(Snowboarder s) throws InterruptedException {
        s.setTempo(random.nextFloat(max)+min);
        mutex.acquire();
        precedente = s;
        classifica.put(s,s.getTempo());
        index++;
        mutex.release();
        possoStampare.release();
        return posizione(s);
    }

    private int posizione(Snowboarder s) throws InterruptedException{
        mutex.acquire();
        int index = 0;
        for(Snowboarder sb:classifica.keySet()){
            if(sb.getNumero()==s.getNumero()){
                mutex.release();
                return index;
            }
            index++;
        }
        mutex.release();
        return index;
    }
    @Override
    protected boolean stampaEprossimo() throws InterruptedException {
        possoStampare.acquire();
        if(precedente != null){
            System.out.println("Ultimo snowboarder: "+precedente.getNumero()+" in "+precedente.getTempo());
            if(precedente.getNumero() == N-1){
                return false;
            }
        }
        possoPartire[index].release();
        return true;
    }

    @Override
    protected void classificaFinale() throws InterruptedException{
        mutex.acquire();
        for(Snowboarder s: classifica.keySet()){
            System.out.println("S: "+s.getNumero()+" --> "+classifica.get(s));
        }
        mutex.release();
    }

    public static void main(String[] args) throws InterruptedException{
        Gara g = new GaraSem();
        g.test();
    }
}
