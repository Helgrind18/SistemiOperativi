package PuntoDiSella;

import java.util.ArrayList;
import java.util.Arrays;

public class Sella {
    public static void main(String[] args) throws InterruptedException {
        int[][] matrice = {
                {2, 7, 2, 5, 2},
                {2, 2, 9, 7, 2},
                {1, 1, 1, 4, 1},
                {2, 2, 2, 9, 2}
        };
        // creiamo n thread che trovano il massimo di una determinata riga della
        // matrice.
        ThreadRiga[] tr = new ThreadRiga[matrice.length];
        for (int i = 0; i < tr.length; i++) {
            tr[i] = new ThreadRiga(matrice[i]);
            tr[i].start();
        }
        System.out.println("Indici per riga");
        for(ThreadRiga t : tr){
            System.out.println(t.getIndice()+" "+ Arrays.toString(t.getRiga())+" = "+t.getValore());
        }
        //creiamo m thread che trovano il minimo di una colonna
        ThreadColonna[] tc = new ThreadColonna[matrice[0].length];
        for (int i = 0; i < tc.length; i++) {
            ArrayList<Integer> colonna = estraiColonna(i, matrice);
            tc[i] = new ThreadColonna(colonna);
            tc[i].start();
        }
        System.out.println("Indici per colonna");
        for(ThreadColonna t : tc){
            System.out.println(t.getIndice()+" "+t.getColonna());
        }
        //abbiamo il thread tr che restituisce l'indice di colonna del massimo della riga i
        //il thread tc che restituisce l'indice di riga del minimo dela colonna j
        for (int i = 0; i < tr.length; i++) {
            //per ogni thread riga, estrapolo la colonna del massimo corrispondente
            //se è anche minimo di quella colonna, allora va bene
            ArrayList<Integer> colonna_massimo = estraiColonna(tr[i].getIndice(),matrice);
            System.out.println("Colonna per indice "+i+" "+tr[i].getIndice());
            if(eMinimo(tr[i].getValore(), colonna_massimo)){
                System.out.println(tr[i].getValore());
                break;
            }
        }
    }

    private static boolean eMinimo(int valore, ArrayList<Integer> colonnaMassimo) {
        System.out.println(colonnaMassimo);
        for(Integer val : colonnaMassimo){
            if(valore > val){
                return false;
            }
        }
        return true;
    }

    private static ArrayList<Integer> estraiColonna(int j, int[][] matrice) {
        ArrayList<Integer> colonna = new ArrayList<>();
        for (int i = 0; i < matrice.length; i++) {
            colonna.add(matrice[i][j]);
        }
        return colonna;
    }
}
