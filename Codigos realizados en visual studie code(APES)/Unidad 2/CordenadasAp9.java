import java.util.Scanner;

public class CordenadasAp9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String texto = "", numero = "";
        double num1 = 0;
        double num2 = 0;
        double angulo = 0;

        System.out.println("Ingrese las coordenadas rectangulares (x,y)");
        System.out.println("Escriba salir para terminar");

        texto = sc.nextLine();

        while (!texto.equalsIgnoreCase("salir")) {

            numero = "";

            for (int i = 0; i < texto.length(); i++) {

                if (texto.charAt(i) == ',') {
                    num1 = Double.parseDouble(numero.trim());
                    numero = "";
                }
                else if (texto.charAt(i) != '(' && texto.charAt(i) != ')') {
                    numero += texto.charAt(i);
                }
            }

            num2 = Double.parseDouble(numero.trim());

            angulo = Math.toDegrees(Math.atan2(num2, num1));

            if (angulo < 0) {
                angulo = angulo + 360;
            }

            System.out.println("\nCoordenadas rectangulares:");
            System.out.println("X: " + num1 + ", Y: " + num2);

            System.out.println("\nCoordenadas polares:");
            System.out.println("Magnitud: " + Math.sqrt(Math.pow(num1, 2) + Math.pow(num2, 2)));
            System.out.println("Angulo: " + angulo + " grados");

            System.out.println("\nIngrese otras coordenadas (x,y) o escriba salir:");
            texto = sc.nextLine();
        }

        System.out.println("Programa finalizado.");

        sc.close();
    }
}
