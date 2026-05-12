// FirmaDigitalManager.java

import java.security.*;

public class FirmaDigitalManager {
    private static final String MENSAJE_ORIGINAL = 
        "El número premiado es el 23";
    private static final String MENSAJE_MODIFICADO = 
        "El número premiado es el 32";

    public static void main(String[] args) {
        try {
            Signature firma = 
                Signature.getInstance("DSA");
            firma.initSign(
                ClavesManager.generarClaves()
                    .getPrivate());
            firma.update(
                MENSAJE_ORIGINAL.getBytes());
            byte[] firmaBytes = firma.sign();

            Signature verificador = 
                Signature.getInstance("DSA");
            verificador.initVerify(
                ClavesManager.generarClaves()
                    .getPublic());
            verificador.update(
                MENSAJE_MODIFICADO.getBytes());

            if (verificador.verify(firmaBytes)) {
                System.out.println("es fiable");
            } else {
                System.out.println(
                    "Atención: el mensaje no es fiable");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
