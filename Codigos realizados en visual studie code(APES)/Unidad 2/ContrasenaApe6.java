import java.util.Scanner;

public class ContrasenaApe6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int MIN_LONGITUD = 8;
        final int MAX_LONGITUD = 20;
        final int REQUIERE_MAYUS = 1;
        final int REQUIERE_DIGITO = 1;

        String contrasena = "";
        char caracter;
        int cantidad_caracteres = 0;
        int mayuscula = 0;
        int digito = 0;
        int es_valida = 0;
        int resultado = 0;
        double mitad = 0;

        System.out.println("VALIDACION DE CONTRASENA");
        System.out.print("Ingrese la contrasena: ");
        contrasena = sc.nextLine();

        cantidad_caracteres = contrasena.length();

        for (int i = 0; i < cantidad_caracteres; i++) {

            caracter = contrasena.charAt(i);

            if (caracter >= 'A' && caracter <= 'Z') {
                mayuscula = 1;
            }

            if (caracter >= '0' && caracter <= '9') {
                digito = 1;
            }
        }

        if (cantidad_caracteres >= MIN_LONGITUD &&
            cantidad_caracteres <= MAX_LONGITUD &&
            mayuscula == REQUIERE_MAYUS &&
            digito == REQUIERE_DIGITO) {

            es_valida = 1;
        }

        if (cantidad_caracteres >= MIN_LONGITUD &&
            cantidad_caracteres <= MAX_LONGITUD) {
            System.out.println("\nLongitud correcta");
        }

        if (mayuscula == 1) {
            System.out.println("Contiene mayuscula");
        }

        if (digito == 1) {
            System.out.println("Contiene digito");
        }

        if (es_valida == 1) {
            resultado = 1;
        } else {
            resultado = 0;
        }

        mitad = resultado / 2.0;

        System.out.println("\nContrasena valida: " + es_valida);
        System.out.println("Mitad del resultado: " + mitad);

        System.out.println("\nCONCLUSIONES");

        if (es_valida == 1) {
            System.out.println("La contrasena cumple los criterios");
        } else {
            System.out.println("La contrasena no cumple los criterios");
        }

        sc.close();
    }
}
