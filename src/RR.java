import java.util.Arrays;

class MioThread extends Thread {
    private String nome;
    private boolean start; // true = già fatto start / false = ancora da fare

    public String getNome() {
        return nome;
    }

    public boolean isStart() {
        return start;
    }

    public void setStart(boolean start) {
        this.start = start;
    }

    public MioThread(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {
        System.out.println("Ciao da " + this);
        try {
            Thread.sleep(1000); // Dorme per simulare l'esecuzione del thread
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String toString() {
        return this.getName() + " " + this.getState() + " " + this.getPriority();
    }
}

public class RR implements Runnable {
    private int numeroThread;
    private MioThread[] array;
    private final long quantumTime = 5000; //ms

    public RR(int numeroThread) {
        if (numeroThread < 1) {
            throw new IllegalArgumentException("Numero Thread non accettabile");
        }
        this.numeroThread = numeroThread;
        array = new MioThread[numeroThread];
        for (int i = 0; i < numeroThread; i++) {
            array[i] = new MioThread("Thread " + i);
        }
    }

    @Override
    public void run() {
        System.out.println("Thread: " + Arrays.toString(array));
        int i = 0;
        int cnt = 0;
        while (cnt < numeroThread*20) {
            MioThread curr = array[i];
            System.out.println(curr);
            if(!curr.isStart()){
                curr.start();
                curr.setStart(true);
            }
            try {
                curr.join(); // Attende che tutti i thread terminino
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (i == numeroThread - 1) {
                i = 0;
            } else {
                i++;
            }
            cnt++;
        }
    }

    public static void main(String[] args) {
        RR roundRobin = new RR(4);
        Thread t = new Thread(roundRobin);
        t.start();
    }
}
