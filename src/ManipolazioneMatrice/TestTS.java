package ManipolazioneMatrice;

import java.util.Scanner;

public class TestTS {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int x = 0;
        int n = 0;
        int m = 0;
        do {
            System.out.print("Inserire il numero di ripetizioni del processo: ");
            x = sc.nextInt();
            System.out.print("Inserire numero righe: ");
            n = sc.nextInt();
            System.out.print("Inserire numero colonne: ");
            m = sc.nextInt();
        } while (x < 0 && n <= 0 && m <= 0);
        int[][] matrice= new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrice[i][j] = 0;
            }
        }
        MatriceID matrix = new MatriceIDSem(matrice);
        System.out.println("Situazione iniziale");
        System.out.println(matrix);
        //adesso bisogna far lavorare i thread
        RigaTS [] righe = new RigaTS[n];
        for (int i = 0; i < n; i++) {
            righe[i] = new RigaTS(matrix,i,x); // oggetto condiviso, riga su cui operare, per quante volte deve farlo
            righe[i].start();
        }
        ColonnaTS[] colonne = new ColonnaTS[m];
        for (int j = 0; j < m; j++) {
            colonne[j] = new ColonnaTS(matrix,j,x);
            colonne[j].start();
        }
        for (RigaTS r: righe){
            r.join();
        }
        for(ColonnaTS c: colonne){
            c.join();
        }
        System.out.println("Fine");
        System.out.println(matrix);
    }
}
