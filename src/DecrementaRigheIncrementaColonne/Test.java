package DecrementaRigheIncrementaColonne;

import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class Test {
        public static void main(String[] args) throws InterruptedException {
            System.out.println("Inserire il numero delle n righe");
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            System.out.println("Inserire il numero delle m colonne");
            int m = sc.nextInt();
            //supponiamo direttamente n ed m positivi
            System.out.println("Inserire per quante volte questo processo deve ripetersi");
            int x = sc.nextInt();
            AtomicInteger [][] matrix = new AtomicInteger[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    matrix[i][j] = new AtomicInteger(0);
                }
            }
            int xAtomic = x;
            System.out.println("Matrice di partenza");
            stampaMatriceAtomic(matrix);
            System.out.println("=============");
            RigaAtomic [] righeAtomic = new RigaAtomic[n];
            ColonnaAtomic [] colonneAtomic = new ColonnaAtomic[m];
            while(xAtomic != 0){
                System.out.println("Andiamo a decrementare le righe");
                for (int i = 0; i < n; i++) {
                    righeAtomic[i] = new RigaAtomic(i,matrix);
                    righeAtomic[i].start();
                }
                for (RigaAtomic rigaAtom : righeAtomic) {
                    rigaAtom.join();
                }
                System.out.println("Righe decrementate");
                stampaMatriceAtomic(matrix);
                System.out.println("Andiamo a incrementare le colonne");
                for (int j = 0; j < m; j++) {
                    colonneAtomic[j]= new ColonnaAtomic(matrix,j);
                    colonneAtomic[j].start();
                }
                for (ColonnaAtomic colonnaAtom: colonneAtomic) {
                    colonnaAtom.join();
                }
                System.out.println("Colonne incrementate");
                stampaMatriceAtomic(matrix);
                System.out.println("Situazione attuale con xAtomic = "+xAtomic);
                xAtomic--;
            }
        }
    private static void stampaMatriceAtomic(AtomicInteger[][] matrice) {
        for (int i = 0; i < matrice.length; i++) {
            System.out.println(Arrays.toString(matrice[i]));
        }
    }
    }

