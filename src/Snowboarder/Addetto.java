package Snowboarder;

public class Addetto extends Thread{
    private Gara g;
    public Addetto(Gara gara) {
        g = gara;
    }

    @Override
    public void run() {
        try {
            while (true){
                boolean prossimo = g.stampaEprossimo();
                if(!prossimo){
                    break;
                }
            }
            g.classificaFinale();
        }catch (InterruptedException e){}
    }
}
