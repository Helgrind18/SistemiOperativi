package FerryBoat;

import java.util.concurrent.TimeUnit;

public class Autovettura extends Thread{
    private FerryBoat fb;
    public Autovettura(FerryBoat fb){
        this.fb = fb;
    }

    @Override
    public void run() {
        try {
            fb.sali();
            fb.parcheggiatiEScendi();
        }catch (InterruptedException e){}
    }
}
