package Snowboarder;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class GaraSem extends Gara{

    private Semaphore possoPartire = new Semaphore(0,true);
    private Semaphore chiamoProssimo = new Semaphore(1);
    private Semaphore sonoArrivato = new Semaphore(0);
    private int personaAttuale = 0;
    private Snowboarder prec = null;
    @Override
    protected void partenza(Snowboarder s) throws InterruptedException {
        possoPartire.acquire();
        prec = s;
        sonoArrivato.release();
    }
    private Random random = new Random();
    @Override
    protected int arrivo(Snowboarder s) throws InterruptedException {
        sonoArrivato.acquire();
        System.out.println("Tocca a "+s.getNumeroSnowboarder());
        int tempo = random.nextInt((5-1)+1)+1;
        System.out.println("Il suo tempo è "+tempo);
        s.setTempo(tempo);
        classifica.put(s,tempo);
        classifica();
        personaAttuale++;
        chiamoProssimo.release();
        return tempo;
    }

    private void classifica() {
        for(Snowboarder s: classifica.keySet()){
            System.out.println(s.getNumeroSnowboarder()+" -> "+s.getTempo());
        }
    }

    @Override
    protected boolean stampaEprossimo() throws InterruptedException {
        chiamoProssimo.acquire();
        if(personaAttuale == N){
            return false;
        }
        if(prec != null){
            System.out.println("Ultimo pilota ad essersi lanciato "+prec.getNumeroSnowboarder()+" che è sceso in "+classifica.get(prec)+" ed è in posizione "+getPosizione(prec));
        }
        possoPartire.release();
        return true;
    }

    private String getPosizione(Snowboarder prec) {
        int i = 0;
        for(Snowboarder s: classifica.keySet()){
            if(prec.getNumeroSnowboarder() == s.getNumeroSnowboarder()){
                return ""+i;
            }
            i++;
        }
        return "";
    }

    @Override
    protected void classificaFinale() throws InterruptedException {
        System.out.println("Tutti i piloti hanno terminato, questa è la classifica");
        for(Snowboarder s: classifica.keySet()){
            System.out.println("S: "+s.getNumeroSnowboarder()+": "+s.getTempo());
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Gara g = new GaraSem();
        g.test();
    }
}
