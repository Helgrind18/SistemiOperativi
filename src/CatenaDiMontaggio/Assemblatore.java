package CatenaDiMontaggio;

import java.util.concurrent.TimeUnit;

public class Assemblatore extends Thread{
    private CatenaDiMontaggio cdm;
    public Assemblatore(CatenaDiMontaggio catenaDiMontaggio) {
        cdm = catenaDiMontaggio;
    }

    @Override
    public void run() {
        try {
            while(!cdm.elementiDaProdurre.isEmpty()){
                int [] elementi = cdm.elementiDaProdurre.getFirst();
                cdm.richiediProduzione(elementi[0],elementi[1]);
                TimeUnit.MILLISECONDS.sleep(20);
                cdm.assembla();
            }
        }catch (InterruptedException e){}
    }
}
