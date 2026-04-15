package SaltoConLAsta;

import java.util.Arrays;

public class Giudice extends Thread{
    private Salto s;
    public Giudice(Salto salto) {
        s = salto;
    }

    @Override
    public void run() {
        try {
            while(s.successivo()){            }
            for (int i = s.classifica.size()-1; i >= 0 ; i--) {
                System.out.println(s.classifica.get(i).getAltezza());
            }
        }catch (InterruptedException e){}
    }
}
