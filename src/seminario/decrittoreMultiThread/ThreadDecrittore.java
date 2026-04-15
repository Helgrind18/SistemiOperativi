package seminario.decrittoreMultiThread;

import seminario.decrittoreSeq.CryptoException;
import seminario.decrittoreSeq.CryptoUtils;

import java.io.IOException;

import static seminario.decrittoreSeq.Sequenziale.parseChiave;

public class ThreadDecrittore extends Thread {
    public int inizio, fine;
    private byte[] inputBytes;
    private ThreadDecrittore[] td;
    private long tempoIniziale;

    public ThreadDecrittore(int start, int end, byte[] inputBytes, ThreadDecrittore[] td) throws IOException {
        this.inizio = start;
        this.fine = end;
        this.inputBytes = inputBytes;
        this.td=td;
        this.tempoIniziale = tempoIniziale;
    }

    public void setInizio(int inizio) {
        this.inizio = inizio;
    }

    public void setFine(int fine) {
        this.fine = fine;
    }

    @Override
    public void run() {
        for (; inizio < fine && !isInterrupted(); inizio++) {
            String key = parseChiave(inizio);
            System.out.println("Chiave = " + key + " con thread " + Thread.currentThread());
            //System.out.println(Thread.currentThread()+" "+inizio+" --> "+fine);
            try {
                if (CryptoUtils.decrypt(key, inputBytes)) {
                    System.out.println("Chiave = " + key + " con thread " + Thread.currentThread());
                    System.out.println(Thread.currentThread().getName() + " contiene il range dov'è presente la chiave ");
                    System.out.println(Thread.currentThread());
                    for (ThreadDecrittore t: td){
                        t.interrupt();
                    }
                    return;
                }
            } catch (CryptoException e) {
                // System.out.println(ex.getMessage());
            }
        }

    }
}
