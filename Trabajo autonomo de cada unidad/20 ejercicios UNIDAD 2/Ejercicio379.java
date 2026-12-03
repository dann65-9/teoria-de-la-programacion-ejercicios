import java.util.Scanner;

public class Ejercicio379 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad = 0, grupo = 0, registro = 0;
        int validos = 0, rechazados = 0, contador = 0;
        int categoria = 0, continuar = 0, grupos = 0;

        double saldo = 0, totalProcesado = 0;
        double suma = 0, promedio = 0;
        double mayor = -1, menor = 10001;
        double sumaGrupo = 0;

        do {
            totalProcesado = 0;
            suma = 0;
            validos = 0;
            rechazados = 0;
            contador = 0;
            mayor = -1;
            menor = 10001;

            System.out.print("Ingrese la cantidad de clientes: ");
            cantidad = sc.nextInt();
            while (cantidad <= 0) {
                System.out.print("Cantidad incorrecta. Ingrese nuevamente: ");
                cantidad = sc.nextInt();
            }
            grupos = (cantidad + 9) / 10;
            for (grupo = 1; grupo <= grupos; grupo++) {
                sumaGrupo = 0;
                System.out.println("\n--- GRUPO " + grupo + " ---");
                for (registro = 1; registro <= 10; registro++) {
                    if (contador < cantidad) {
                        saldo = -1;
                        while (saldo < 0 || saldo > 10000) {
                            System.out.print("Ingrese el saldo del cliente: ");
                            saldo = sc.nextDouble();
                            if (saldo < 0 || saldo > 10000) {
                                System.out.println("Saldo invalido. Intente nuevamente.");
                                rechazados++;
                            }
                        }

                        contador++;
                        validos++;
                        suma += saldo;
                        sumaGrupo += saldo;
                        totalProcesado += saldo;

                        if (saldo > mayor) {
                            mayor = saldo;
                        }

                        if (saldo < menor) {
                            menor = saldo;
                        }

                        if (saldo == 0) {
                            System.out.println("Cliente sin saldo");
                        } else {
                            if (saldo >= 5000) {
                                System.out.println("Cliente con saldo elevado");
                            } else {
                                System.out.println("Cliente con saldo disponible");
                            }
                        }

                        if (saldo == 0) {
                            categoria = 1;
                        } else {
                            if (saldo <= 1000) {
                                categoria = 2;
                            } else {
                                if (saldo <= 5000) {
                                    categoria = 3;
                                } else {
                                    categoria = 4;
                                }
                            }
                        }

                        switch (categoria) {
                            case 1:
                                System.out.println("Clasificacion: Sin saldo");
                                break;
                            case 2:
                                System.out.println("Clasificacion: Bajo");
                                break;
                            case 3:
                                System.out.println("Clasificacion: Medio");
                                break;
                            case 4:
                                System.out.println("Clasificacion: Alto");
                                break;
                        }
                    }
                }

                System.out.println("Total del grupo: $" + sumaGrupo);
            }

            promedio = suma / validos;

            System.out.println("\n--- INFORME FINAL ---");
            System.out.println("Total procesado: $" + totalProcesado);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: $" + promedio);
            System.out.println("Mayor saldo: $" + mayor);
            System.out.println("Menor saldo: $" + menor);

            if (promedio == 0) {
                System.out.println("Clasificacion final: Sin saldo");
            } else {
                if (promedio <= 1000) {
                    System.out.println("Clasificacion final: Bajo");
                } else {
                    if (promedio <= 5000) {
                        System.out.println("Clasificacion final: Medio");
                    } else {
                        System.out.println("Clasificacion final: Alto");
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
