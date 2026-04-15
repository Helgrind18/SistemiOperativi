package CasaDiCuraa;

public class Paziente extends Thread{
    private CasaDiCura c;
    public Paziente(CasaDiCura casaDiCura) {
        c = casaDiCura;
    }

    @Override
    public void run() {
        try {
            c.pazienteEntra();
            c.pazienteEsci();
            System.out.println("Il paziente "+Thread.currentThread().getName()+" esce dalla sala");
        }catch (InterruptedException e){}
    }
}
