package ProdottoScalareThread;

import java.util.Scanner;

/*Si realizzi un’applicazione multithreaded che calcola il prodotto scalare di
due array di interi di dimensione n.*/
//dati due vettori, si chiama prodotto scalare a * b = ax*bx+ay*by+az*bz
public class ProdottoScalareFraInteri {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Prodotto scalare fra array di interi");
        int [] a = {1,2,3,4,5,6,7,8,9,10,11,12};
        int [] b = {7,8,9,10,11,12,13,14,15,16,17,18};
        //devo calcolare il prodotto fra a e b, allora suddivido i due array
        //in due sotto array, calcolo il prodotto da un indice di inizio, ad uno di fine
        //e poi unisco
        Scanner sc = new Scanner(System.in);
        int m = 0;
        do{
            System.out.println("Inserire un divisore di "+a.length);
             m = sc.nextInt();
        }while (a.length % m != 0);
        ProdottoScalare [] prodotti = new ProdottoScalare[a.length/m];
        for (int i = 0; i < prodotti.length; i++) {
            System.out.println("i = "+i+" m*i = "+m*i+" m*i+m= "+((m*i)+m));
            ProdottoScalare pi = new ProdottoScalare(m*i,(m*i)+m,a,b);
            pi.start();
            prodotti[i] = pi;
        }
        for(ProdottoScalare p : prodotti){
            p.join();
        }
        int somma = 0;
        for (int i = 0; i < prodotti.length; i++) {
            somma += prodotti[i].getProdotto();
        }
        System.out.println(somma);


    }
}
