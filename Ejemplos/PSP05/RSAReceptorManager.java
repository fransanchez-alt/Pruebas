// RSAReceptorManager.java


import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;

public class RSAReceptorManager {
    public static void main(String[] args) {
        try {
            Cipher descifrador = 
                Cipher.getInstance("RSA");
            descifrador.init(
                Cipher.DECRYPT_MODE,
                ClavesManager.getClavePrivada());
            byte[] mensajeDescifrado = 
                descifrador.doFinal(
                    ClavesManager.getClavePública()
                        .getEncoded());
            System.out.println(
                new String(mensajeDescifrado,
                    StandardCharsets.UTF_8));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}