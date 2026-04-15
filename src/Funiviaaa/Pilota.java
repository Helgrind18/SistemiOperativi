package Funiviaaa;

public class Pilota extends Thread{
    private Funivia f;
    public Pilota(Funivia funivia) {
        f = funivia;
    }

    @Override
    public void run() {
        try {
            while (true){
                f.pilotaStart();
                f.pilotaEnd();
            }
        }catch (InterruptedException e){}
    }
}
