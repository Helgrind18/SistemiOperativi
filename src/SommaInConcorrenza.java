public class SommaInConcorrenza {
    public static void main(String[] args) throws InterruptedException {
        //vogliamo sommare i primi 100 numeri
        int start = 1;
        int end = 100;
        Sommatore primaMeta = new Sommatore(start,end/2);
        Sommatore secondaMeta = new Sommatore((end/2)+1,end);
        //calcolo il risultato
        primaMeta.start();
        secondaMeta.start();
        primaMeta.join();
        secondaMeta.join();
        System.out.println(primaMeta.getSomma()+secondaMeta.getSomma());
    }
}
class Sommatore extends Thread{
    private int da, a, somma;
    public Sommatore(int da, int a) {
        this.da = da;
        this.a = a;
    }

    @Override
    public void run() {
        Thread t = Thread.currentThread();
        System.out.println("Thread attualmente in esecuzione: "+t.getId()+" stato = "+t.getState());
        for (int i = da; i <= a; i++) {
            somma+=i;
        }
    }

    public int getSomma()
    {  return somma;

    }
}
