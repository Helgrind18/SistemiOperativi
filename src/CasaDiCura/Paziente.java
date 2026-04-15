package CasaDiCura;

public class Paziente extends Thread {
    private CasaDiCura c;
    public Paziente (CasaDiCura c){
        this.c = c;
    }
    public void run(){
        try {
            c.pazienteEntra();
            c.pazienteEsci();
        }catch (InterruptedException e){}
    }
}
