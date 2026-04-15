package SaltoConLastaaa;

public class Guidice extends Thread{
    private Salto s;
    public Guidice(Salto salto) {
        s = salto;
    }
    private boolean successivo;
    @Override
    public void run() {
        try {
            while(true){
                successivo = s.successivo();
                if(!successivo){
                    return;
                }
            }
        }catch (InterruptedException e){}
    }
}
