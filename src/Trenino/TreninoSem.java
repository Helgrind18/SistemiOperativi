package Trenino;

import java.util.concurrent.Semaphore;

public class TreninoSem extends Trenino {
    private Semaphore mutex = new Semaphore(1);
    private Semaphore possoFarSalire = new Semaphore(0);
    private Semaphore possoFarScendere = new Semaphore(1);
    private Semaphore possoFarMuovere = new Semaphore(0);
    private Semaphore salitaCabina = new Semaphore(0);
    private Semaphore [] uscitaCabina = new Semaphore[numCabine];

    public TreninoSem() {
        for (int i = 0; i < numCabine; i++) {
            //salitaCabina[i] = new Semaphore(0);
            uscitaCabina[i] = new Semaphore(0);
        }
    }

    @Override
    protected void turSali() throws InterruptedException {
        mutex.acquire();
        personeInAttesa++;
        mutex.release();
        salitaCabina.acquire();
        mutex.acquire();
        super.cabine[index]++;
        personeInAttesa--;
        System.out.println("Un turista sale, persone presenti nella cabina " + index + " = " + cabine[index]);
        if (cabine[index] == super.numCabine) {
            //posso effettuare uno scatto
            System.out.println("Allora effettuo uno scatto");
            possoFarMuovere.release();
        }
        mutex.release();
    }

    @Override
    protected void turScendi() throws InterruptedException {
        uscitaCabina[index].acquire();
        mutex.acquire();
        cabine[index]--;
        System.out.println("Esce una persona " + cabine[index]);
        if (cabine[index] == 0) {
            System.out.println("Non ci sono più persone per quella cabina, allora permetto di farne salire altre ");
            possoFarSalire.release();
        }
        mutex.release();
    }

    @Override
    protected void impFaiScendere() throws InterruptedException {
        possoFarScendere.acquire();
        System.out.println("Qui con "+index+" => "+cabine[index]);
        if (cabine[index] != 0) {
            System.out.println("Faccio scendere la cabina numero " + index);
            uscitaCabina[index].release(numCabine);
            return;
        }
        possoFarSalire.release();
    }

    @Override
    protected void impFaiSalire() throws InterruptedException {
        possoFarSalire.acquire();
        System.out.println("Qui con "+index);
        if (personeInAttesa >= numCabine) {
            System.out.println("Ci sono almeno 10 persone "+personeInAttesa);
            salitaCabina.release(numCabine); // rilascio 10 permessi ai thread clienti per salire nella cabina
        } else {
            possoFarMuovere.release();
        }
    }

    @Override
    protected void impMuovi() throws InterruptedException {
        possoFarMuovere.acquire();
        index = (index + 1) % numCabine; //da vedere
        System.out.println("Muovo di uno scatto, la prossima cabina a svuotarsi sarà " + index);
        possoFarScendere.release();
    }

    public static void main(String[] args) throws InterruptedException{
        Trenino t = new TreninoSem();
        t.test(150);
    }
}
