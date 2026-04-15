package ContoCorrente;

public class ContoCorrenteTest {
    public static void main(String[] args) throws InterruptedException {
        int depositoIniziale = 100_000;
        ContoCorrente cc = new ContoCorrenteAI(depositoIniziale);
        int numeroCorrentisti = 200;
        int importo = 100;
        int numeroOperazioni = 5000;
        testContoCorrente(cc,numeroCorrentisti,importo,numeroOperazioni);

        if(cc.getDeposito() == depositoIniziale){
            System.out.println("Corretto! il deposito finale è "+cc.getDeposito());
        }
        else{
            System.out.println("Errato! il deposito iniziale era "+depositoIniziale+" invece il risultato ottenuto è "+cc.getDeposito());
        }
    }

    private static void testContoCorrente(ContoCorrente cc, int numeroCorrentisti, int importo, int numeroOperazioni) throws InterruptedException {
        //per ogni correntista, ossia per ogni thread, crea un oggetto thread, lo avvia
        Correntista [] correntisti = new Correntista[numeroCorrentisti];
        for (int i = 0; i < numeroCorrentisti; i++) {
            correntisti[i] = new Correntista(cc,importo,numeroOperazioni);
        }
        //ma gli elementi all'interno dell'array sono oggetti che estendono l'interfaccia runnable, non la classe Threads
        //quindi creiamo un array tale che ogni elemento sia la copia dei correntisti, ma creandoli come thread, e facciamoli partire
        Thread [] threadCorrentisti = new Thread[numeroCorrentisti];
        for (int i = 0; i < threadCorrentisti.length; i++) {
            threadCorrentisti[i] = new Thread(correntisti[i]);
            threadCorrentisti[i].start();
        }
        for (int i = 0; i < numeroCorrentisti; i++) {
            //ho avviato correttamente tutti i thread e
            // devo far aspettare la funzione chiamante al fine
            //di restituire un risultato
            threadCorrentisti[i].join();
        }
    }
}
