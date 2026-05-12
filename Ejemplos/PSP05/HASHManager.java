// HASHManager.java


import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HASHManager {
    private static final String ALGORITMO = "SHA-256";

    public static byte[] getDigest(String mensaje)
            throws NoSuchAlgorithmException {
        MessageDigest algoritmo = 
            MessageDigest.getInstance(ALGORITMO);
        algoritmo.reset();
        algoritmo.update(mensaje.getBytes());
        return algoritmo.digest();
    }

    public static boolean compararResumenes(
            byte[] resumen1, byte[] resumen2) {
        MessageDigest algoritmo = 
            MessageDigest.getInstance(ALGORITMO);
        return MessageDigest.isEqual(resumen1, resumen2);
    }
}