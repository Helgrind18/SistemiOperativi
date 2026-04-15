package ProdottoScalareThread;

import java.util.Arrays;

public class ProdottoScalare extends Thread {
    private int da, a, prodotto;
    private int[] array1;
    private int[] array2;

    public ProdottoScalare(int da, int a, int [] primo, int [] secondo) {
        this.da = da;
        this.a = a;
        int delta = a-da;
        this.array1 = new int[delta];
        int j = da;
        for (int i = 0; i < array1.length; i++) {
            array1[i] = primo[j];
            j++;
        }
        System.out.println("Primo array = "+ Arrays.toString(array1));
        j = da;
        this.array2 = new int[delta];
        for (int i = 0; i < array2.length; i++) {
            array2[i] = secondo[j];
            j++;
        }
        System.out.println("Secondo array = "+ Arrays.toString(array2));

    }

    public int getProdotto() throws InterruptedException {

        return prodotto;
    }

    @Override
    public void run() {
        Thread t = Thread.currentThread();
        System.out.println("Thread attualmente in esecuzione: " + t.getName() + " --> " + t.getState());
        for (int i = 0; i < array1.length; i++) {
            prodotto += array1[i] * array2[i];
        }
        System.out.println("Risultato intermedio per "+t.getName()+"= "+prodotto);

    }
}
