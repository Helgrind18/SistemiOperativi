package Cronometro;

public class Cronometro extends Thread {
    private   int numSecondi = 1;
    @Override
    public void run() {
        while (!this.isInterrupted()) {
            //continuiamo ad iterare, ossia ad aggiornare il counter
            //fintanto che non si genera un'interruzione
            try {
                Thread.sleep(1000); // simuliamo un cronometro, ossia "dormire" 1 secondo
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().isInterrupted());
                System.out.println("Uscita anomala, stato di " + Thread.currentThread().getName() + ": " + Thread.currentThread().getState());
                break;
            }
            System.out.println(numSecondi + "\n");
            numSecondi++;
        }
    }

    public int getNumSecondi() {
        return numSecondi;
    }
}
