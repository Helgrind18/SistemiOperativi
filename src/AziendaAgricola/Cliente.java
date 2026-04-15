package AziendaAgricola;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread {
    private int ID;
    private AziendaAgricola azienda;
    private Random random = new Random(); // serve per determinare quanti sacchi un cliente dovrà prendere
    private int scelta; // serve per determinare quanti sacchi dovrà prendere un cliente
    public Cliente(int i, AziendaAgricola aziendaAgricola) {
        this.ID = i;
        azienda = aziendaAgricola;
    }

    @Override
    public void run() {
        try{
            /*ogni cliente che arriva in azienda effettua le seguenti operazioni
             * 1) decide quanti sacchi di terriccio acquistare (un numero random compreso fra 1 e 10)
             * Si presenta in cassa e paga i sacchetti
             * va in magazzina e ritira i sacchetti da spostare in auto. ogni cliente ritira i sacchi di terriccio uno alla volta,
             * spendendo 1 minuti per ogni spostamento*/
            scelta = decisione();
            System.out.println("Il cliente "+ID+" ha deciso di prendere "+scelta+" sacchi");
            azienda.paga(scelta);
            while (scelta != 0){
                System.out.println("Al cliente "+ID+" restano ancora "+scelta+" sacchi da prelevare e ci sono ancora "+azienda.numeroSacchettiInMagazzino+" sacchi in magazzino");
                azienda.ritira();
                //TimeUnit.SECONDS.sleep(5);
                trasporto();
                scelta--;
            }
        }catch (InterruptedException e){

        }
    }

    private void trasporto() throws InterruptedException {
        System.out.println(this+" sta trasportando in macchina");
        TimeUnit.SECONDS.sleep(1);
    }

    private int decisione() throws InterruptedException {
        scelta = random.nextInt((10 - 1) + 1) + 1;
        System.out.println("Il cliente "+ID+" aspetta per "+scelta+" secondi");
        //TimeUnit.SECONDS.sleep(scelta);
        return scelta;
    }

    @Override
    public String toString() {
       return "Cliente "+ID+" con "+scelta+" sacchi da prelevare";
    }
}
