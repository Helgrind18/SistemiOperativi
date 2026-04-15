package ManipolazioneMatrice;
import java.util.Scanner;

public class TestNTS {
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
        int [][] matriceNTS = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matriceNTS[i][j] = 0;
            }
        }
        MatriceID matrix = new MatriceIDNTS (matriceNTS);
        System.out.println("Situazione iniziale");
        System.out.println(matrix);
        //adesso bisogna far lavorare i thread
        RigaNTS[] righe = new RigaNTS[n];
        for (int i = 0; i < n; i++) {
            righe[i] =  new RigaNTS(matrix,i,x);
            righe[i].start();
        }
        System.out.println("Dopo aver eliminato le righe");
        System.out.println(matrix);
        ColonnaNTS[] colonne = new ColonnaNTS[m];
        for (int j = 0; j < m; j++) {
            colonne[j] = new ColonnaNTS(matrix,j,x);
            colonne[j].start();
        }
        for (int i = 0; i < n; i++) {
            righe[i].join();
        }
        for (int i = 0; i < m; i++) {
            colonne[i].join();
        }
        System.out.println("Situazione finale");
        System.out.println(matrix);

    }
}
