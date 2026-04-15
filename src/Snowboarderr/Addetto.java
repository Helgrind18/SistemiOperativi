package Snowboarderr;

public class Addetto extends Thread{
    private Gara g;
    public Addetto(Gara gara) {
        g = gara;
    }

    private boolean inizio;
    @Override
    public void run() {
        try {
            while(true){
                inizio = g.stampaEprossimo();
                if(!inizio){
                    System.out.println("Tutti i concorrenti hanno compiuto il salto, questa è la classifica");
                    g.classificaFinale();
                    return;
                }
            }
        }catch (InterruptedException e){}
    }
}
