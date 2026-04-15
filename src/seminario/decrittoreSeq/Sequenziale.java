package seminario.decrittoreSeq;
import java.io.*;
public class Sequenziale {
    public static void main(String[] args) throws IOException, CryptoException {
        int chiave = 0;
        String windowsInputPath = "C:\\Users\\chris\\Desktop\\Sistemi Operativi\\src\\sisop\\seminario\\decrittoreSeq\\document2024_A.encrypted";
        File inputFile = new File(windowsInputPath);
        if (!inputFile.exists()) {
            throw new FileNotFoundException("File input non trovato");
        }
        byte[] inputBytes = new byte[(int) inputFile.length()];
        FileInputStream fis= new FileInputStream(inputFile);
        fis.read(inputBytes);
        for (; chiave <Integer.MAX_VALUE ; chiave++) {
            try {
                String key = parseChiave(chiave);
                System.out.println("Chiave = " + key);
                if (CryptoUtils.decrypt(key, inputBytes)) {
                    System.out.println("Ho trovato la chiave " + chiave);
                    break;
                }
            } catch (CryptoException e) {
                
            }

        }

    }

    public static String parseChiave(int chiave) {
        return String.format("%016d", chiave);
    }
}
