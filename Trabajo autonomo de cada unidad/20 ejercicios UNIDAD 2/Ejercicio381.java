import java.util.Scanner;

public class Ejercicio381 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cantidad, grupos, grupo, registro;
        int distancia, contador, validos, rechazados;
        int mayor, menor, continuar = 1;
        double suma, sumaGrupo, promedio;
        while (continuar == 1) {

            System.out.print("Ingrese la cantidad de conductores: ");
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
            menor = 501;
            grupos = (cantidad + 9) / 10;

            for (grupo = 1; grupo <= grupos; grupo++) {
                sumaGrupo = 0;
                System.out.println("\nGrupo " + grupo);

                for (registro = 1; registro <= 10; registro++) {

                    if (contador < cantidad) {

                        System.out.print("Ingrese la distancia recorrida: ");
                        distancia = sc.nextInt();

                        while (distancia < 1 || distancia > 500) {
                            System.out.println("Distancia invalida.");
                            System.out.print("Ingrese nuevamente: ");
                            distancia = sc.nextInt();
                            rechazados++;
                        }

                        contador++;
                        validos++;
                        suma += distancia;
                        sumaGrupo += distancia;

                        if (distancia > mayor) {
                            mayor = distancia;
                        }

                        if (distancia < menor) {
                            menor = distancia;
                        }

                        if (distancia <= 50) {
                            System.out.println("Viaje corto");

                            if (distancia <= 25) {
                                System.out.println("Recorrido muy corto");
                            }

                        } else if (distancia <= 150) {
                            System.out.println("Viaje medio");

                        } else if (distancia <= 300) {
                            System.out.println("Viaje largo");

                        } else {
                            System.out.println("Viaje muy largo");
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
            System.out.println("Mayor distancia: " + mayor);
            System.out.println("Menor distancia: " + menor);

            if (promedio <= 50) {
                System.out.println("Clasificacion final: Corta");

            } else if (promedio <= 150) {
                System.out.println("Clasificacion final: Media");

            } else if (promedio <= 300) {
                System.out.println("Clasificacion final: Larga");

            } else {
                System.out.println("Clasificacion final: Muy larga");
            }

            System.out.print("\nDesea repetir la operacion? 1=Si, 2=No: ");
            continuar = sc.nextInt();

            while (continuar != 1 && continuar != 2) {
                System.out.print("Opcion invalida. Ingrese 1 o 2: ");
                continuar = sc.nextInt();
            }
        }

        sc.close();
    }
}