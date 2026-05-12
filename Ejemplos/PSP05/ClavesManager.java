// ClavesManager.java

import java.io.*;
import java.nio.file.Files;
import java.security.*;
import java.security.spec.*;
import javax.crypto.Cipher;

public class ClavesManager {
    private static final String FICHERO_CLAVE_PUBLICA = 
        "clave_publica.key";
    private static final String FICHERO_CLAVE_PRIVADA = 
        "clave_privada.key";

    public static KeyPair generarClaves()
            throws Exception {
        KeyPairGenerator generador = 
            KeyPairGenerator.getInstance("RSA");
        generador.initialize(2048);
        KeyPair claves = generador.generateKeyPair();
        guardarClaves(claves);
        return claves;
    }

    public static void guardarClaves(KeyPair claves)
            throws Exception {
        FileOutputStream fos = new FileOutputStream(
            FICHERO_CLAVE_PUBLICA);
        fos.write(claves.getPublic().getEncoded());
        fos.close();
        fos = new FileOutputStream(FICHERO_CLAVE_PRIVADA);
        fos.write(claves.getPrivate().getEncoded());
        fos.close();
    }

    public static PublicKey getClavePública()
            throws Exception {
        byte[] bytesClavePublica = Files.readAllBytes(
            new File(FICHERO_CLAVE_PUBLICA).toPath());
        KeyFactory keyFactory = 
            KeyFactory.getInstance("RSA");
        EncodedKeySpec publicKeySpec = 
            new X509EncodedKeySpec(bytesClavePublica);
        return keyFactory.generatePublic(publicKeySpec);
    }

    public static PrivateKey getClavePrivada()
            throws Exception {
        byte[] bytesClavePrivada = Files.readAllBytes(
            new File(FICHERO_CLAVE_PRIVADA).toPath());
        KeyFactory keyFactory = 
            KeyFactory.getInstance("RSA");
        PKCS8EncodedKeySpec privateKeySpec = 
            new PKCS8EncodedKeySpec(bytesClavePrivada);
        return keyFactory.generatePrivate(privateKeySpec);
    }
}