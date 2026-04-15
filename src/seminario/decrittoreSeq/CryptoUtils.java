package seminario.decrittoreSeq;

import java.io.*;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

public class CryptoUtils {
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES";



    public static boolean decrypt(String key, byte[] inputBytes)
            throws CryptoException {
        return (doCrypto(Cipher.DECRYPT_MODE, key, inputBytes));
    }

    // Metodo privato per eseguire l'operazione di crittografia o decrittografia
    private static boolean doCrypto(int cipherMode, String key, byte[] inputbytes) throws CryptoException {
        try {
            Key secretKey = new SecretKeySpec(key.getBytes(), ALGORITHM);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(cipherMode, secretKey);
            byte[] outputBytes = cipher.doFinal(inputbytes);
            if (new String(outputBytes).contains("SISOP-corsoA")) {
                System.out.println(new String(outputBytes));
                System.out.println("Chiave = " + key + " con thread " + Thread.currentThread());
                System.out.println(Thread.currentThread().getName() + " contiene il range dov'è presente la chiave ");
                return true;
            }
        } catch (NoSuchPaddingException | NoSuchAlgorithmException | InvalidKeyException | BadPaddingException |
                 IllegalBlockSizeException ex) {
            throw new CryptoException("", ex);
        }
        return false;
    }
}
