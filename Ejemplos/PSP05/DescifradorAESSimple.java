// DescifradorAESSimple.java

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.security.Key;

public class DescifradorAESSimple {
    public static void main(String[] args) {
        final int LONGITUD_BLOQUE = 16;
        final String NOMBRE_FICHERO = "mensaje_cifrado.txt";
        final String PASSWORD = "MellamoSpiderman";
        try {
            AESSimpleManager mgr = new AESSimpleManager();
            Key clave = mgr.obtenerClave(
                PASSWORD, LONGITUD_BLOQUE);
            BufferedReader br = new BufferedReader(
                new FileReader(NOMBRE_FICHERO));
            String textoCifrado = br.readLine();
            br.close();
            String textoDescifrado = 
                mgr.descifrar(textoCifrado, clave);
            System.out.println(textoDescifrado);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}