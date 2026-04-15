package SalaTV;

public class Persona extends Thread{
    private SalaTV s;
    public Persona(SalaTV salaTV) {
        s = salaTV;
    }

    private int scelta;

    @Override
    public void run() {
        try {
            scelta = s.sceglie();
            s.entra(scelta);
            s.guarda(scelta);
            s.esce(scelta);
        }catch (InterruptedException e){}
    }
}
