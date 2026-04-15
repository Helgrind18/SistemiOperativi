package CallCenterrrrr;

import java.util.concurrent.Semaphore;

public class CallCenterSem extends CallCenter{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore possoRichiedereAssistenza = new Semaphore(numOperatori,true);
    private Semaphore [] possoFornireAssistenza = new Semaphore[numOperatori];
    private Semaphore [] possoTerminareChiamata = new Semaphore[numOperatori];
    private Semaphore [] possoChiamareCliente = new Semaphore[numOperatori];

    @Override
    protected void richiediAssistenza() throws InterruptedException {
        possoRichiedereAssistenza.acquire();
        Cliente c =(Cliente) Thread.currentThread();
        setOperatore(c);
        possoFornireAssistenza[c.getNumOperatore()].release();
    }

    private void setOperatore(Cliente c) throws InterruptedException{
        mutex.acquire();
        for(Operatore o : oc){
            if (o.iseLibero()){
                c.setNumOperatore(o.getTipo());
                o.seteLibero(false);
                break;
            }
        }
        mutex.release();
    }

    @Override
    protected void fornisciAssistenza() throws InterruptedException {
        mutex.acquire();
        Operatore o = (Operatore) Thread.currentThread();
        mutex.release();
        possoFornireAssistenza[o.getTipo()].acquire();
        possoTerminareChiamata[o.getTipo()].release();
    }

    @Override
    protected void terminaChiamata() throws InterruptedException {
        mutex.acquire();
        Cliente c = (Cliente) Thread.currentThread();
        mutex.release();
        possoTerminareChiamata[c.getNumOperatore()].acquire();
        possoChiamareCliente[c.getNumOperatore()].release();
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        mutex.acquire();
        Operatore o = (Operatore) Thread.currentThread();
        o.seteLibero(true);
        mutex.release();
        possoChiamareCliente[o.getTipo()].acquire();
        possoRichiedereAssistenza.release();
    }

    public CallCenterSem() {
        for (int i = 0; i < numOperatori; i++) {
            possoFornireAssistenza[i] = new Semaphore(0);
            possoTerminareChiamata[i] = new Semaphore(0);
            possoChiamareCliente[i] = new Semaphore(0);
        }
    }



    public static void main(String[] args) {
        CallCenter c = new CallCenterSem();
        c.test();
    }
}
