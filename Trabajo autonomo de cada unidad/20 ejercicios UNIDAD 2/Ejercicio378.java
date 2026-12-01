import java.util.Scanner;

public class Ejercicio378 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad = 0, grupo = 0, registro = 0;
        int stock = 0, totalProcesado = 0;
        int validos = 0, rechazados = 0;
        int mayor = -1, menor = 1001;
        int contador = 0, categoria = 0;
        int continuar = 0;

        double suma = 0, promedio = 0;
        int sumaGrupo = 0;

        do {

            totalProcesado = 0;
            validos = 0;
            rechazados = 0;
            suma = 0;
            mayor = -1;
            menor = 1001;
            contador = 0;

            System.out.print("Ingrese la cantidad de productos: ");
            cantidad = sc.nextInt();
            while (cantidad <= 0) {
                System.out.print("Cantidad incorrecta. Ingrese nuevamente: ");
                cantidad = sc.nextInt();
            }

            int grupos = (cantidad + 9) / 10;

            for (grupo = 1; grupo <= grupos; grupo++) {

                sumaGrupo = 0;

                System.out.println("\n--GRUPO " + grupo + " --");

                for (registro = 1; registro <= 10; registro++) {

                    if (contador < cantidad) {

                        stock = -1;

                        while (stock < 0 || stock > 1000) {

                            System.out.print("Ingrese el stock (0-1000): ");
                            stock = sc.nextInt();

                            if (stock < 0 || stock > 1000) {
                                System.out.println("Registro rechazado. Intente nuevamente.");
                                rechazados++;
                            }
                        }

                        contador++;
                        validos++;

                        suma += stock;
                        sumaGrupo += stock;
                        totalProcesado += stock;

                        if (stock > mayor) {
                            mayor = stock;
                        }

                        if (stock < menor) {
                            menor = stock;
                        }

                        if (stock == 0) {
                            System.out.println("Sin existencias");
                        } else {
                            if (stock <= 10) {
                                System.out.println("Existencias criticas");
                            } else {
                                System.out.println("Producto disponible");
                            }
                        }

                        if (stock == 0) {
                            categoria = 1;
                        } else {
                            if (stock <= 10) {
                                categoria = 2;
                            } else {
                                if (stock <= 100) {
                                    categoria = 3;
                                } else {
                                    if (stock <= 500) {
                                        categoria = 4;
                                    } else {
                                        categoria = 5;
                                    }
                                }
                            }
                        }

                        switch (categoria) {
                            case 1:
                                System.out.println("Clasificacion: Sin existencias");
                                break;

                            case 2:
                                System.out.println("Clasificacion: Critico");
                                break;

                            case 3:
                                System.out.println("Clasificacion: Bajo");
                                break;

                            case 4:
                                System.out.println("Clasificacion: Medio");
                                break;

                            case 5:
                                System.out.println("Clasificacion: Alto");
                                break;
                        }
                    }
                }

                System.out.println("Total procesado del grupo: " + sumaGrupo);
            }
            promedio = suma / validos;

            System.out.println("\n--INFORME FINAL--");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);

            if (promedio == 0) {
                System.out.println("Clasificacion final: Sin existencias");
            } else {
                if (promedio <= 10) {
                    System.out.println("Clasificacion final: Critico");
                } else {
                    if (promedio <= 100) {
                        System.out.println("Clasificacion final: Bajo");
                    } else {
                        if (promedio <= 500) {
                            System.out.println("Clasificacion final: Medio");
                        } else {
                            System.out.println("Clasificacion final: Alto");
                        }
                    }
                }
            }

            System.out.print("\nDesea realizar otra operacion? (SI / NO): ");
            String respuesta = sc.next();
            continuar = respuesta.equalsIgnoreCase("SI") ? 1 : 2;

            while (continuar != 1 && continuar != 2) {
                System.out.print("Opcion incorrecta. Ingrese SI (1) o NO (2): ");
                respuesta = sc.next();
                continuar = respuesta.equalsIgnoreCase("SI") ? 1 : 2;
            }

        } while (continuar == 1);

        System.out.println("\nPrograma finalizado.");
        sc.close();
    }
}

