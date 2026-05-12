// RSAEmisorManager.java

import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;

public class RSAEmisorManager {
    private static final String DATOS = 
        "El código de acceso es 1513.";

    public static void main(String[] args) {
        try {
            Cipher encryptCipher = 
                Cipher.getInstance("RSA");
            encryptCipher.init(
                Cipher.ENCRYPT_MODE,
                ClavesManager.getClavePública());
            byte[] mensajeCifradoBytes = 
                encryptCipher.doFinal(
                    DATOS.getBytes(
                        StandardCharsets.UTF_8));
            ClavesManager.getClavePública();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
