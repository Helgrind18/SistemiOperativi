package CallCenterr;

import java.util.concurrent.TimeUnit;

public class Operatore extends Thread{
    private CallCenter cc;
    private int id;
    public Operatore(CallCenter callCenter, int ID) {
        cc = callCenter;
        id =ID;
    }

    public int getIdOperatore() {
        return id;
    }

    @Override
    public void run() {
        try {
            while(true){
                cc.prossimoCliente();
                cc.fornisciAssistenza();
            }
        }catch (InterruptedException e){}
    }
}
