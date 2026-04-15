package ManipolazioneMatrice;

import java.util.Scanner;

public class TestTSSemafori {
    public static void main(String[] args) {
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
        //adesso bisogna far lavorare i thread con i semafori. l'idea sarebbe quella di far lavorare un thread su una riga ed uno su una colonna
        //solo se il semaforo sia verde


    }
}
