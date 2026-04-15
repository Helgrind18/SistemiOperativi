package CallCenterrrr;

import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private CallCenter cc;
    public Cliente(CallCenter callCenter) {
        cc = callCenter;
    }

    private int operatoreAssociato;

    public int getOperatoreAssociato() {
        return operatoreAssociato;
    }

    public void setOperatoreAssociato(int operatoreAssociato) {
        this.operatoreAssociato = operatoreAssociato;
    }

    @Override
    public void run() {
        try {
            cc.richiediAssistenza();

            cc.terminaChiamata();
        }catch (InterruptedException e){}
    }
}
