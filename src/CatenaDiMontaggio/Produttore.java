package CatenaDiMontaggio;

import java.util.concurrent.TimeUnit;

public class Produttore extends Thread{
    private CatenaDiMontaggio cdm;
    private int tipo;
    public Produttore(CatenaDiMontaggio catenaDiMontaggio, int i) {
        cdm = catenaDiMontaggio;
        tipo = i;
    }

    @Override
    public void run() {
        try {
            while(!cdm.elementiDaProdurre.isEmpty()){
                cdm.produci(tipo);
            }
        }catch (InterruptedException e){}
    }
}
