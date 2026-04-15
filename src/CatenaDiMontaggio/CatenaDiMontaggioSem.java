package CatenaDiMontaggio;

import java.util.Arrays;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class CatenaDiMontaggioSem extends CatenaDiMontaggio{
    private Semaphore mutex = new Semaphore(1); // per gestire la sezione critica
    private Semaphore [] partiDaProdurre = {new Semaphore(0), new Semaphore(0)};
    private Semaphore possoAssemblare = new Semaphore(0);
    private Semaphore possoRichiedereProduzione = new Semaphore(1);
    private boolean rilascio = false;
    @Override
    public void richiediProduzione(int pezziSx, int pezziDx) throws InterruptedException {
        possoRichiedereProduzione.acquire();
        System.out.println("Richiedo produzione di "+ Arrays.toString(elementiDaProdurre.getFirst()));
        rilascio = false;
        partiDaProdurre[1].release(pezziDx);
    }

    @Override
    public void produci(int tipo) throws InterruptedException {
        if(tipo == 1){
            if(elementiDaProdurre.getFirst()[tipo] != 0) {
                partiDaProdurre[tipo].acquire();
                mutex.acquire();
                System.out.println("Sto producendo un tipo "+tipo);
                super.elementiDaProdurre.getFirst()[1]--;
                TimeUnit.MILLISECONDS.sleep(10);
                if(elementiDaProdurre.getFirst()[tipo] == 0){
                    if(!rilascio){
                        rilascio = true;
                        System.out.println("Passo alla parte "+(1-tipo)+" perchè "+ Arrays.toString(elementiDaProdurre.getFirst()));
                        partiDaProdurre[0].release(elementiDaProdurre.getFirst()[0]);
                        mutex.release();
                        return;
                    }
                }
                mutex.release();
            }
        }
        if(tipo == 0){
            if(elementiDaProdurre.getFirst()[tipo] != 0) {
                partiDaProdurre[tipo].acquire();
                mutex.acquire();
                System.out.println("Sto producendo un tipo "+tipo);
                super.elementiDaProdurre.getFirst()[tipo]--;
                TimeUnit.MILLISECONDS.sleep(15);
                mutex.release();
            }
            if(elementiDaProdurre.getFirst()[tipo] == 0){
                System.out.println("Passo alla fase di assemblaggio perchè "+ Arrays.toString(elementiDaProdurre.getFirst()));
                possoAssemblare.release();
                return;
            }
        }
    }

    @Override
    public void assembla() throws InterruptedException {
        possoAssemblare.acquire();

        System.out.println("Ora assemblatore assembla");
        System.out.println(Arrays.toString(elementiDaProdurre.removeFirst()));
        possoRichiedereProduzione.release();
    }

    public static void main(String[] args) throws InterruptedException{
        CatenaDiMontaggio cdm = new CatenaDiMontaggioSem();
        cdm.test(3,4);
    }
}
