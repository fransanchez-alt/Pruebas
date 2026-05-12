// AESSimpleManager.java

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class AESSimpleManager {

    public Key obtenerClave(String password, int longitud)
            throws Exception {
        byte[] key = new SecretKeySpec(
            password.getBytes(), 0, longitud, "AES")
                .getEncoded();
        return new SecretKeySpec(key, "AES");
    }

    public void cifrar(String textoEnClaro, Key clave)
            throws Exception {
        Cipher cipher = 
            Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, clave);
        String textoCifrado = cipher
            .doFinal(textoEnClaro.getBytes())
            .toString();
        java.io.PrintWriter pw = 
            new java.io.PrintWriter(
                new java.io.File("mensaje_cifrado.txt"));
        pw.write(textoCifrado);
        pw.close();
        System.out.println("El mensaje se ha cifrado.");
    }

    public String descifrar(String textoCifrado, Key clave)
            throws Exception {
        Cipher cipher = 
            Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, clave);
        byte[] textoEnClaro = cipher.doFinal(
            java.util.Base64.getDecoder()
                .decode(textoCifrado));
        return new String(textoEnClaro);
    }
}
