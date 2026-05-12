// CifradorAESSimple.java

import java.security.Key;
import java.util.Scanner;

public class CifradorAESSimple {
    public static void main(String[] args) {
        final int LONGITUD_BLOQUE = 16;
        final String NOMBRE_FICHERO = "mensaje_cifrado.txt";
        final String PASSWORD = "MellamoSpiderman";
        final String TEXTO_EN_CLARO = 
            "La clave secreta de la caja";
        try {
            AESSimpleManager mgr = new AESSimpleManager();
            Key clave = mgr.obtenerClave(
                PASSWORD, LONGITUD_BLOQUE);
            mgr.cifrar(TEXTO_EN_CLARO, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
