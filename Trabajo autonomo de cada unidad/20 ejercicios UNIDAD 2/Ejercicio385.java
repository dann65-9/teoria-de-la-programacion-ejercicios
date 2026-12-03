import java.util.Scanner;

public class Ejercicio385 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad, grupos, grupo, registro;
        int puntuacion, contador, validos, rechazados;
        int mayor, menor, continuar = 1;

        float suma, sumaGrupo, promedio;

        do {

            System.out.print("Ingrese la cantidad de participantes: ");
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
            menor = 501;

            grupos = (cantidad + 9) / 10;

            for (grupo = 1; grupo <= grupos; grupo++) {

                sumaGrupo = 0;

                System.out.println("\nGrupo " + grupo);

                for (registro = 1; registro <= 10; registro++) {

                    if (contador < cantidad) {

                        System.out.print("Ingrese la puntuacion: ");
                        puntuacion = sc.nextInt();

                        while (puntuacion < 0 || puntuacion > 500) {
                            System.out.println("Puntuacion invalida.");
                            System.out.print("Ingrese nuevamente: ");
                            puntuacion = sc.nextInt();
                            rechazados++;
                        }

                        contador++;
                        validos++;

                        suma += puntuacion;
                        sumaGrupo += puntuacion;

                        if (puntuacion > mayor) {
                            mayor = puntuacion;
                        }

                        if (puntuacion < menor) {
                            menor = puntuacion;
                        }

                        if (puntuacion <= 100) {
                            System.out.println("Desempeno bajo");

                            if (puntuacion <= 50) {
                                System.out.println("Desempeno muy bajo");
                            }

                        } else if (puntuacion <= 250) {
                            System.out.println("Desempeno medio");

                        } else if (puntuacion <= 400) {
                            System.out.println("Desempeno alto");

                        } else {
                            System.out.println("Desempeno excelente");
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
            System.out.println("Mayor puntuacion: " + mayor);
            System.out.println("Menor puntuacion: " + menor);

            if (promedio <= 100) {
                System.out.println("Clasificacion final: Bajo");

            } else if (promedio <= 250) {
                System.out.println("Clasificacion final: Medio");

            } else if (promedio <= 400) {
                System.out.println("Clasificacion final: Alto");

            } else {
                System.out.println("Clasificacion final: Excelente");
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