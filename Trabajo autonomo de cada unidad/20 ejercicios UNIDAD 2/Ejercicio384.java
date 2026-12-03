import java.util.Scanner;

public class Ejercicio384 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad, grupos, grupo, registro;
        int prioridad, contador, validos, rechazados;
        int mayor, menor, continuar = 1;

        float suma, sumaGrupo, promedio;

        do {

            System.out.print("Ingrese la cantidad de pacientes: ");
            cantidad = sc.nextInt();

            while (cantidad <= 0) {
                System.out.print("Cantidad invalida. Ingrese nuevamente: ");
                cantidad = sc.nextInt();
            }
            contador = 0;
            validos = 0;
            rechazados = 0;
            suma = 0;
            mayor = 0;
            menor = 101;
            grupos = (cantidad + 9) / 10;

            for (grupo = 1; grupo <= grupos; grupo++) {

                sumaGrupo = 0;
                System.out.println("\nGrupo " + grupo);

                for (registro = 1; registro <= 10; registro++) {
                    if (contador < cantidad) {
                        System.out.print("Ingrese el nivel de prioridad: ");
                        prioridad = sc.nextInt();

                        while (prioridad < 1 || prioridad > 100) {
                            System.out.println("Prioridad invalida.");
                            System.out.print("Ingrese nuevamente: ");
                            prioridad = sc.nextInt();
                            rechazados++;
                        }

                        contador++;
                        validos++;
                        suma += prioridad;
                        sumaGrupo += prioridad;

                        if (prioridad > mayor) {
                            mayor = prioridad;
                        }

                        if (prioridad < menor) {
                            menor = prioridad;
                        }

                        if (prioridad <= 25) {
                            System.out.println("Prioridad baja");

                            if (prioridad <= 10) {
                                System.out.println("Atencion no urgente");
                            }

                        } else if (prioridad <= 50) {
                            System.out.println("Prioridad media");

                        } else if (prioridad <= 75) {
                            System.out.println("Prioridad alta");

                        } else {
                            System.out.println("Prioridad critica");
                        }
                    }
                }

                System.out.println("Total del grupo: " + sumaGrupo);
            }

            promedio = suma / validos;
            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + suma);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor prioridad: " + mayor);
            System.out.println("Menor prioridad: " + menor);

            if (promedio <= 25) {
                System.out.println("Clasificacion final: Baja");

            } else if (promedio <= 50) {
                System.out.println("Clasificacion final: Media");

            } else if (promedio <= 75) {
                System.out.println("Clasificacion final: Alta");

            } else {
                System.out.println("Clasificacion final: Critica");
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