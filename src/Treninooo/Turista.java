package Treninooo;

public class Turista extends Thread{
    private Trenino t;
    public Turista(Trenino trenino) {
        t = trenino;
    }

    private int cabinaAssociata ;
    public void setCabina (int cabina){
        cabinaAssociata = cabina;
    }
    public int getCabinaAssociata(){
        return cabinaAssociata;
    }
    @Override
    public void run() {
        try {
            t.turSali();
            t.turScendi();
        }catch (InterruptedException e){}
    }
}
