import java.util.Scanner;

public class Ejercicio382 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad, grupos, grupo, registro;
        int libros, contador, validos, rechazados;
        int mayor, menor, continuar = 1;

        double suma, sumaGrupo, promedio;

        do {

            System.out.print("Ingrese la cantidad de lectores: ");
            cantidad = sc.nextInt();

            while (cantidad <= 0) {
                System.out.print("Cantidad invalida. Ingrese nuevamente: ");
                cantidad = sc.nextInt();
            }

            contador = 0;
            validos = 0;
            rechazados = 0;
            suma = 0;
            mayor = -1;
            menor = 31;
            grupos = (cantidad + 9) / 10;

            for (grupo = 1; grupo <= grupos; grupo++) {

                sumaGrupo = 0;
                System.out.println("\nGrupo " + grupo);

                for (registro = 1; registro <= 10; registro++) {

                    if (contador < cantidad) {

                        System.out.print("Ingrese los libros prestados: ");
                        libros = sc.nextInt();

                        while (libros < 0 || libros > 30) {
                            System.out.println("Dato invalido.");
                            System.out.print("Ingrese nuevamente: ");
                            libros = sc.nextInt();
                            rechazados++;
                        }

                        contador++;
                        validos++;
                        suma += libros;
                        sumaGrupo += libros;

                        if (libros > mayor) {
                            mayor = libros;
                        }

                        if (libros < menor) {
                            menor = libros;
                        }

                        if (libros == 0) {
                            System.out.println("Sin prestamos");

                        } else if (libros <= 5) {
                            System.out.println("Prestamo bajo");

                            if (libros <= 2) {
                                System.out.println("Prestamo minimo");
                            }

                        } else if (libros <= 15) {
                            System.out.println("Prestamo medio");

                        } else {
                            System.out.println("Prestamo alto");
                        }
                    }
                }

                System.out.println("Total del grupo: " + sumaGrupo);
            }

            promedio = suma / validos;
            System.out.println("\n-- INFORME FINAL --");
            System.out.println("Total procesado: " + suma);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);

            if (promedio == 0) {
                System.out.println("Clasificacion final: Sin prestamos");

            } else if (promedio <= 5) {
                System.out.println("Clasificacion final: Bajo");

            } else if (promedio <= 15) {
                System.out.println("Clasificacion final: Medio");

            } else {
                System.out.println("Clasificacion final: Alto");
            }

            System.out.print("\nDesea repetir la operacion? 1=Si, 2=No: ");
            continuar = sc.nextInt();

            while (continuar != 1 && continuar != 2) {
                System.out.print("Opcion invalida. Ingrese 1 o 2: ");
                continuar = sc.nextInt();
            }

        } while (continuar == 1);

        sc.close();
    }
}