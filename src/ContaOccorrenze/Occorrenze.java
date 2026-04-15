package ContaOccorrenze;

/*Si realizzi un’applicazione multithreaded che, data una matrice
di interi A e due numeri interi x ed y, verifica se nella matrice A
il numero di ripetizioni di x è strettamente maggiore del
numero di ripetizioni di y.
• Se A è costituita da k righe, l’applicazione dovrà utilizzare k
thread, ciascuno dei quali conterà le ripetizioni di x ed y in una
determinata riga di A.
• Si definisca un main che inizializzi la matrice A e gli interi x ed y,
conta il numero di ripetizioni di x ed y in A utilizzando un
insieme di thread che operano in parallelo, ed infine stampa
true se x è più presente di y, false altrimenti.*/
public class Occorrenze {
    public static void main(String[] args) throws InterruptedException {
        int[][] A = {
                {2, 7, 2, 5, 2},
                {2, 2, 9, 7, 2},
                {1, 1, 1, 4, 1},
                {2, 2, 2, 9, 2}
        };
        int x = 5;
        int y = 2;
        ThreadRiga [] tr = new ThreadRiga[A.length];
        for (int i = 0; i < tr.length; i++) {
            tr[i] = new ThreadRiga(A[i],x,y);
            tr[i].start();
        }
        //io ho avviato i thread, loro calolano il risultato, se però non dico al main di
        //aspettare, allora avrei un output non deterministico
        for (ThreadRiga thread : tr) {
            thread.join();
        }
        int cntX = 0;
        int cntY = 0;
        for (int i = 0; i < tr.length; i++) {
            cntX += tr[i].getCntX();
            cntY += tr[i].getCntY();
        }
        System.out.println(cntX+" "+cntY);
        System.out.println(cntX < cntY);
    }
}
