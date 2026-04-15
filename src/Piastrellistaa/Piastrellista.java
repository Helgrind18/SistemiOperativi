package Piastrellistaa;

import java.util.concurrent.TimeUnit;

public class Piastrellista extends Thread{
    public Pavimento p;
    public int tipo;
    public int colonnaAssociata;
    public int rigaPiastrellista;
    public Piastrellista(Pavimento pavimento, int tipo, int colonnaAssociata) {
        p = pavimento;
        this.tipo = tipo;
        this.colonnaAssociata = colonnaAssociata;
    }

    public void setRigaPiastrellista(int rigaPiastrellista) {
        this.rigaPiastrellista = rigaPiastrellista;
    }

    public void setColonnaAssociata(int colonnaAssociata) {
        this.colonnaAssociata = colonnaAssociata;
    }

    public int getRigaPiastrellista() {
        return rigaPiastrellista;
    }

    public int getColonnaAssociata() {
        return colonnaAssociata;
    }

    @Override
    public void run() {
        try {
            while (true){
                System.out.println("Tocca a "+Thread.currentThread().getName());
                String inizio = p.inizia(tipo);
                if(inizio == null){
                    System.out.println("Non sono più presenti lavori di tipo "+tipo);
                    return ;
                }
               // attendi();
                p.finisci(tipo,inizio);
                System.out.println("L'operaio si riposa");
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }
    private void attendi() throws InterruptedException{
        if(tipo == 0){
            TimeUnit.SECONDS.sleep(4);
        }
        else TimeUnit.SECONDS.sleep(2);
    }
}
