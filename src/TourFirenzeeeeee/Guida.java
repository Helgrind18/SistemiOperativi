package TourFirenzeeeeee;

import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    private AgenziaViaggi a;
    public Guida(AgenziaViaggi agenziaViaggi) {
        a = agenziaViaggi;
    }

    @Override
    public void run() {
        try {
            while (true){
                a.attendiFormazioneGruppo();
                System.out.println("Descrivo le attività del viaggio");
                TimeUnit.SECONDS.sleep(1);
                a.visitaInizia();
                a.visitaFine();
            }
        }catch (InterruptedException e){}
    }
}
