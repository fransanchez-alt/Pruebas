// ValidadorCredenciales.java

import java.io.File;
import java.nio.file.Files;
import java.util.Scanner;

public class ValidadorCredenciales {
    private static final String ENCODING_TYPE = "UTF-8";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Introduce identificador (email):");
            String identificador = sc.nextLine();
            System.out.print("Introduce contraseña:");
            String password = sc.nextLine();

            byte[] resumen_almacenado = Files.readAllBytes(
                new File(identificador + ".credencial")
                    .toPath());

            if (HASHManager.compararResumenes(
                    HASHManager.getDigest(password),
                    resumen_almacenado)) {
                System.out.println("Autorizado");
            } else {
                System.out.println(
                    "Error de validación");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
