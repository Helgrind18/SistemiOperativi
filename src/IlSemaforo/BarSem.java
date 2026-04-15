package IlSemaforo;

import java.util.concurrent.Semaphore;

public class BarSem extends IlSemaforo{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore possoPagare = new Semaphore(0,true);
    private Semaphore possoOrdinare = new Semaphore(numClienti);
    private Semaphore possoChiudere = new Semaphore(0);
    private Semaphore possoPreparare = new Semaphore(0);

    @Override
    public void ordinaCocktail(int tipo) throws InterruptedException {
        possoOrdinare.acquire();
        mutex.acquire();
        super.clientiAttuali++;
        super.ordinazioni[tipo]++;
        mutex.release();
        if(clientiAttuali == super.numClienti){
            possoPreparare.release();
        }
    }

    @Override
    public void preparaCocktail() throws InterruptedException {
        possoPreparare.acquire();
        System.out.println("Ho preparato le code di cazzo ");
        possoPagare.release(clientiAttuali);
    }

    @Override
    public void beviEpaga(int tipo) throws InterruptedException {
        possoPagare.acquire();
        mutex.acquire();
        System.out.println("Ho bevuto il cocktail, mi dirigo alla cassa");
        System.out.println("Ho bevuto un cocktail di tipo "+tipo);
        incasso += prezzo[tipo];
        clientiAttuali--;
        mutex.release();
        if(clientiAttuali == 0){
            possoChiudere.release();
        }
    }

    @Override
    public void chiudiBar() throws InterruptedException {
        possoChiudere.acquire();
        System.out.println("Chiudo il bar");
    }

    public static void main(String[] args) throws InterruptedException{
        IlSemaforo ils = new BarSem();
        ils.test(5);
    }
}
