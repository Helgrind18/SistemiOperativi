package seminario.decrittoreMultiThread;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;


public class Parallelo {

    // 1301761103
    public static void main(String[] args) throws InterruptedException, IOException {
        long tempoIniziale = System.nanoTime();
        int nCore = Runtime.getRuntime().availableProcessors();
        int porzione = Integer.MAX_VALUE / nCore;
        int resto = (Integer.MAX_VALUE) % nCore;
        System.out.println("MAX Value = " + Integer.MAX_VALUE);
        System.out.println("nCore " + nCore + " porzione = " + porzione + " resto = " + resto);
        String InputPath = "/home/helgrind/IdeaProjects/SistemiOperativi/src/seminario/decrittoreSeq/document2024_A.encrypted";
        int start = 0;
        int end = 0;
        File crittato = new File(InputPath);
        if (!crittato.exists()) {
            throw new FileNotFoundException("Percorso specificato inesistente");
        }
        FileInputStream fis = new FileInputStream(crittato);
        byte[] inputBytes = new byte[(int) crittato.length()];
        fis.read(inputBytes);
        fis.close();
        ThreadDecrittore[] td = new ThreadDecrittore[nCore];
        for (int i = 0; i < (td.length / 2) - 1; i++) {
            start = end;
            end = start + porzione;
            td[i] = new ThreadDecrittore(start, end, inputBytes, td); // passo flag come dato condiviso
            //td[i].start();
            System.out.println("Start = " + start + " end = " + end + " " + td[i].getName() + " end - start = " + (end - start));
        }
        int chiave = 1301761103;
        ThreadDecrittore corretto = new ThreadDecrittore(chiave - 10, chiave + 1000, inputBytes, td);
        td[td.length / 2] = corretto;
        corretto.start();
        for (int i = (td.length / 2) + 1; i < td.length - 1; i++) {
            start = end;
            end = start + porzione;
            td[i] = new ThreadDecrittore(start, end, inputBytes, td); // passo flag come dato condiviso
            //td[i].start();
            System.out.println("Start = " + start + " end = " + end + " " + td[i].getName() + " end - start = " + (end - start));
        }
        ThreadDecrittore tda = new ThreadDecrittore(end, end + porzione + resto, inputBytes, td);
        td[td.length - 1] = tda;
        System.out.println("Start = " + end + " end = " + (end + porzione + resto) + " " + td[td.length - 1].getName() + " end - start = " + ((end + porzione + resto) - end));
        //td[td.length - 1].start();
        System.out.println(Arrays.toString(td));
        for(ThreadDecrittore t : td){
            t.join();
        }
    }
}
