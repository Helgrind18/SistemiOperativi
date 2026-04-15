package seminario.decrittoreMultiThread;
/*
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ParalleloGruppi {
    public static void main(String[] args) throws IOException {
        long tempoIniziale = System.nanoTime();
        int nCore = 150;//Runtime.getRuntime().availableProcessors();
        int porzione = Integer.MAX_VALUE /nCore;
        int resto = (Integer.MAX_VALUE) % nCore;
        System.out.println("MAX Value = " + Integer.MAX_VALUE);
        System.out.println("nCore " + nCore + " porzione = " + porzione + " resto = " + resto);
        String windowsInputPath = "C:\\Users\\01_06_23\\IdeaProjects\\SistemiOperativi\\src\\seminario\\decrittoreSeq\\document2024_A.encrypted";
        int start = 0;
        int end = 0;
        File crittato = new File(windowsInputPath);
        if (!crittato.exists()) {
            throw new FileNotFoundException("Percorso specificato inesistente");
        }
        FileInputStream fis= new FileInputStream(crittato);
        byte[] inputBytes = new byte[(int) crittato.length()];
        fis.read(inputBytes);
        fis.close();
        System.out.println(new String(inputBytes));
        ThreadGroup tg= new ThreadGroup("gruppo");
        for (int i = 0; i < nCore-1; i++) {
            start = end;
            end = start + porzione;
            ThreadDecrittore tdi= new ThreadDecrittore(start,end,inputBytes,tg,Thread.currentThread().getName(),tempoIniziale);
            System.out.println(Thread.currentThread().getName());
            tdi.start();
            System.out.println("Start = " + start + " end = " + end + " " +" end - start = "+(end-start));
        }
        ThreadDecrittore tda= new ThreadDecrittore(end,end+porzione+resto,inputBytes,tg,Thread.currentThread().getName(),tempoIniziale);
        tda.start();
        System.out.println("Start = " + end + " end = " + (end+porzione+resto) + " " +" end - start = "+((end+porzione+resto)-end));
    }
}*/
