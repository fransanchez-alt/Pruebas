// ClavesManager.java (DSA)
package es.paraninfo.psp.dsa;

import java.io.*;
import java.nio.file.Files;
import java.security.*;
import java.security.spec.*;

public class ClavesManagerFirma {
    private static final String FICHERO_CLAVE_PUBLICA = 
        "clave_publica.key";
    private static final String FICHERO_CLAVE_PRIVADA = 
        "clave_privada.key";

    public static KeyPair generarClaves() throws Exception {
        KeyPairGenerator generador =  KeyPairGenerator.getInstance("DSA");
        generador.initialize(512);
        KeyPair claves = generador.generateKeyPair();
        //guardarClaves(claves);
        return claves;
    }

    public static void guardarClaves(KeyPair claves)
            throws Exception {
        FileOutputStream fos = new FileOutputStream(FICHERO_CLAVE_PUBLICA);
        fos.write(claves.getPublic().getEncoded());
        fos.close();
        fos = new FileOutputStream(FICHERO_CLAVE_PRIVADA);
        fos.write(claves.getPrivate().getEncoded());
        fos.close();
    }
     public static PublicKey getClavePublica() throws Exception {
        File ficheroClavePublica = new File(FICHERO_CLAVE_PUBLICA);
        byte[] bytesClavePublica = Files.readAllBytes(ficheroClavePublica.toPath());
        KeyFactory keyFactory = KeyFactory.getInstance("DSA");
        EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(bytesClavePublica);
        PublicKey clavePublica = keyFactory.generatePublic(publicKeySpec);
        return clavePublica;
    }

    public static PrivateKey getClavePrivada() throws Exception {
        File ficheroClavePrivada = new File(FICHERO_CLAVE_PRIVADA);
        byte[] bytesClavePrivada = Files.readAllBytes(ficheroClavePrivada.toPath());
        KeyFactory keyFactory = KeyFactory.getInstance("DSA");
        EncodedKeySpec publicKeySpec = new PKCS8EncodedKeySpec(bytesClavePrivada);
        PrivateKey clavePrivada = keyFactory.generatePrivate(publicKeySpec);
        return clavePrivada;
    }

    public static void main(String[] args) {
        try {
            KeyPair claves = generarClaves();
            guardarClaves(claves);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}