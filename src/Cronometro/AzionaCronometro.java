package Cronometro;

import java.util.Scanner;

public class AzionaCronometro {
    public static void main(String[] args) {
        System.out.println("Premi invio per avviare il cronometro!");
        Scanner sc = new Scanner(System.in);
        Cronometro c = new Cronometro();
        sc.nextLine();
        c.start(); //avviamo il cronometro
        System.out.println("Premi invio per teminare");
        sc.nextLine(); // terminiamo il cronometro e a seconda di quando lo terminiamo avremo due stampe diverse
        c.interrupt();
        System.out.println("Programma terminato: "+c.getNumSecondi());
        sc.close();
    }
}
