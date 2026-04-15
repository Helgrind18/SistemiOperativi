package SaltoConLastaaaa;

public class Giudice extends Thread{
    public Gara g;
    public Giudice(Gara gara) {
        g = gara;
    }
    private boolean successivo;
    @Override
    public void run() {
        try {
            while (true){
                successivo = g.successivo();
                if(!successivo){
                    stampaClassifica();
                    return;
                }
            }
        }catch (InterruptedException e){}
    }

    private void stampaClassifica() {
        for (Saltatore s : g.classifica.keySet()){
            System.out.println("S:"+s.getNumero()+" --> "+s.getAltezza());
        }
    }
}
