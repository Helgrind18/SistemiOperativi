package GalleriaDegliUffiziiiiii;

import java.util.Arrays;
import java.util.Random;

public abstract class Galleria {
    protected int numeroGuide = 5;
    protected Guida [] guide = new Guida [numeroGuide];
    protected final int maxPersoneGuida = 30;
    private Random random = new Random();
    public abstract void iniziaVisita(int lingua) throws InterruptedException;
    public abstract void esci(int lingua) throws InterruptedException;
    public abstract void attendiVisitatori(int lingua) throws InterruptedException;
    public abstract void terminaVisita(int lingua) throws InterruptedException;
    protected int [] cntppl = {0,0,0,0,0};
    private Visitatore[] visitatores;

    public void test(int numVisitatori) throws InterruptedException{
        for (int i = 0; i < numeroGuide; i++) {
            guide[i] = new Guida (this,i);
            guide[i].setDaemon(true);
           // System.out.println(Arrays.toString(guide));
            guide[i].start();
        }
        visitatores = new Visitatore[numVisitatori];
        for (int i = 0; i < numVisitatori; i++) {
            int lingua = random.nextInt(5);
            Visitatore v = new Visitatore(this,lingua);
           // System.out.println("Creo il visitatore con lingua = "+lingua);
            cntppl[lingua]++;
            visitatores[i] = v;
          //  TimeUnit.SECONDS.sleep(1);
        }
        System.out.println("CNTPPL ="+ Arrays.toString(cntppl));
        for (int i = 0; i < numVisitatori; i++) {
            visitatores[i].start();
        }

    }
}
