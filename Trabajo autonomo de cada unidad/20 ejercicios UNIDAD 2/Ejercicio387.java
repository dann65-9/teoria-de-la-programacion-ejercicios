import java.util.Scanner;

public class Ejercicio387 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad, grupos, grupo, registro;
        int horas, contador, validos, rechazados;
        int mayor, menor, continuar = 1;

        float suma, sumaGrupo, promedio;

        do {

            System.out.print("Ingrese la cantidad de trabajadores: ");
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
            menor = 241;

            grupos = (cantidad + 9) / 10;

            for (grupo = 1; grupo <= grupos; grupo++) {

                sumaGrupo = 0;

                System.out.println("\nGrupo " + grupo);

                for (registro = 1; registro <= 10; registro++) {

                    if (contador < cantidad) {

                        System.out.print("Ingrese las horas trabajadas: ");
                        horas = sc.nextInt();

                        while (horas < 0 || horas > 240) {
                            System.out.println("Horas invalidas.");
                            System.out.print("Ingrese nuevamente: ");
                            horas = sc.nextInt();
                            rechazados++;
                        }

                        contador++;
                        validos++;

                        suma += horas;
                        sumaGrupo += horas;

                        if (horas > mayor) {
                            mayor = horas;
                        }

                        if (horas < menor) {
                            menor = horas;
                        }

                        if (horas <= 40) {
                            System.out.println("Jornada baja");

                            if (horas <= 20) {
                                System.out.println("Asistencia reducida");
                            }

                        } else if (horas <= 120) {
                            System.out.println("Jornada media");

                        } else if (horas <= 200) {
                            System.out.println("Jornada alta");

                        } else {
                            System.out.println("Jornada muy alta");
                        }
                    }
                }

                System.out.println("Total del grupo: " + sumaGrupo);
            }

            promedio = suma / validos;

            System.out.println("\n-- INFORME FINAL --");
            System.out.println("Total procesado: " + suma + " horas");
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio + " horas");
            System.out.println("Mayor cantidad de horas: " + mayor);
            System.out.println("Menor cantidad de horas: " + menor);

            if (promedio <= 40) {
                System.out.println("Clasificacion final: Baja");

            } else if (promedio <= 120) {
                System.out.println("Clasificacion final: Media");

            } else if (promedio <= 200) {
                System.out.println("Clasificacion final: Alta");

            } else {
                System.out.println("Clasificacion final: Muy alta");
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