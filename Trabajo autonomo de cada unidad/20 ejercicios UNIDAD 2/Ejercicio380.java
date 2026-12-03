import java.util.Scanner;

public class Ejercicio380 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int cantidad = 0, grupo = 0, registro = 0;
        int produccion = 0, totalProcesado = 0;
        int validos = 0, rechazados = 0, contador = 0;
        int mayor = -1, menor = 2001;
        int categoria = 0, continuar = 1, grupos = 0;
        double suma = 0, promedio = 0;
        int sumaGrupo = 0;

        while (continuar == 1) {
            totalProcesado = 0;
            validos = 0;
            rechazados = 0;
            contador = 0;
            suma = 0;
            mayor = -1;
            menor = 2001;
            System.out.print("Ingrese la cantidad de operarios: ");
            cantidad = sc.nextInt();

            while (cantidad <= 0) {
                System.out.print("Cantidad incorrecta. Ingrese nuevamente: ");
                cantidad = sc.nextInt();
            }

            grupos = (cantidad + 9) / 10;
            for (grupo = 1; grupo <= grupos; grupo++) {

                sumaGrupo = 0;
                System.out.println("\n-- GRUPO " + grupo + " --");
                for (registro = 1; registro <= 10; registro++) {

                    if (contador < cantidad) {
                        produccion = -1;

                        while (produccion < 10 || produccion > 2000) {
                            System.out.print("Ingrese la produccion (10-2000): ");
                            produccion = sc.nextInt();

                            if (produccion < 10 || produccion > 2000) {
                                System.out.println("Produccion invalida. Intente nuevamente.");
                                rechazados++;
                            }
                        }

                        contador++;
                        validos++;
                        suma += produccion;
                        sumaGrupo += produccion;
                        totalProcesado += produccion;

                        if (produccion > mayor) {
                            mayor = produccion;
                        }

                        if (produccion < menor) {
                            menor = produccion;
                        }

                        if (produccion <= 100) {
                            System.out.println("Produccion baja");
                        } else {
                            if (produccion <= 1000) {
                                System.out.println("Produccion normal");
                            } else {
                                System.out.println("Produccion excelente");
                            }
                        }

                        if (produccion <= 100) {
                            categoria = 1;
                        } else {
                            if (produccion <= 500) {
                                categoria = 2;
                            } else {
                                if (produccion <= 1000) {
                                    categoria = 3;
                                } else {
                                    categoria = 4;
                                }
                            }
                        }

                        switch (categoria) {

                            case 1:
                                System.out.println("Clasificacion: Baja");
                                break;

                            case 2:
                                System.out.println("Clasificacion: Media");
                                break;

                            case 3:
                                System.out.println("Clasificacion: Alta");
                                break;

                            case 4:
                                System.out.println("Clasificacion: Excelente");
                                break;
                        }
                    }
                }

                System.out.println("Total del grupo: " + sumaGrupo);
            }

            promedio = suma / validos;
            System.out.println("\n--INFORME FINAL-- ");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor produccion: " + mayor);
            System.out.println("Menor produccion: " + menor);

            if (promedio <= 100) {
                System.out.println("Clasificacion final: Baja");
            } else {
                if (promedio <= 500) {
                    System.out.println("Clasificacion final: Media");
                } else {
                    if (promedio <= 1000) {
                        System.out.println("Clasificacion final: Alta");
                    } else {
                        System.out.println("Clasificacion final: Excelente");
                    }
                }
            }

             System.out.print("\nDesea realizar otra operacion? (SI / NO): ");
            String opcion = sc.next();
            continuar = opcion.equalsIgnoreCase("SI") ? 1 : 2;
            while (continuar != 1 && continuar != 2) {
                System.out.print("Opcion incorrecta. Ingrese SI (1) o NO (2): ");
                opcion = sc.next();
                continuar = opcion.equalsIgnoreCase("SI") ? 1 : 2;
            }

        } while (continuar == 1);

        System.out.println("\nPrograma finalizado.");
        sc.close();
    }
}

       
