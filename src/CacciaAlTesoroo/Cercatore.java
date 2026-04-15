package CacciaAlTesoroo;

import java.util.Random;

public class Cercatore extends Thread{
    private MappaDelTesoro m;
    private boolean [][]mappa;
    public Cercatore(MappaDelTesoro mappaDelTesoro) {
        m = mappaDelTesoro;
        mappa = new boolean[m.N][m.M]; // false = cella non vista
    }
    private boolean inizio, termina;
    private int x,y;
    private Random random = new Random();
    public void run() {
        try {
            while (true){
                scegliXY();
                inizio = m.iniziaRicerca(x,y);
                if(!inizio){
                    System.out.println("Il gioco è terminato");
                    return;
                }
                termina = m.terminaRicerca(x,y);
                if(termina){
                    System.out.println("Ho vinto! "+Thread.currentThread().getName()+" "+x+";"+y);
                    return;
                }
            }
        }catch (InterruptedException e){}
    }

    private void scegliXY() {
        x = random.nextInt(mappa.length);
        y = random.nextInt(mappa[0].length);
        while(mappa[x][y]){
            x = random.nextInt(mappa.length);
            y = random.nextInt(mappa[0].length);
        }
        System.out.println("Prossima cella da visitare: ("+x+";"+y+")");
        mappa[x][y] = true;
    }
}
