package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;

public abstract class ThreadStampa extends Thread{
    //questa classe si occupa di definire il metodo stampa per i suoi figli

    //mutex = 0 perchè il primo dei due thread che viene inizializzato stampa
    //il secondo aspetterà una release del primo
    protected String stampa;

    public ThreadStampa(String stampa) {
        if(stampa.isBlank()) throw new IllegalArgumentException(stampa+" vuoto");
        this.stampa = stampa;
    }
    public void stampa(){
        System.out.print(stampa);
    }

}
