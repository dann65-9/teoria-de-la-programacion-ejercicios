import java.util.Scanner;

public class Ejercicio883 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int cantidad, grupos, grupo, registro;
        int consumo, contador, validos, rechazados;
        int mayor, menor, continuar = 1;
        double suma, sumaGrupo, promedio;

        do {

            System.out.print("Ingrese la cantidad de medidores: ");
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
            menor = 1001;

            grupos = (cantidad + 9) / 10;

            for (grupo = 1; grupo <= grupos; grupo++) {

                sumaGrupo = 0;

                System.out.println("\nGrupo " + grupo);

                for (registro = 1; registro <= 10; registro++) {

                    if (contador < cantidad) {

                        System.out.print("Ingrese el consumo en kWh: ");
                        consumo = sc.nextInt();

                        while (consumo < 1 || consumo > 1000) {
                            System.out.println("Consumo invalido.");
                            System.out.print("Ingrese nuevamente: ");
                            consumo = sc.nextInt();
                            rechazados++;
                        }

                        contador++;
                        validos++;

                        suma += consumo;
                        sumaGrupo += consumo;

                        if (consumo > mayor) {
                            mayor = consumo;
                        }

                        if (consumo < menor) {
                            menor = consumo;
                        }

                        if (consumo <= 100) {
                            System.out.println("Consumo bajo");

                            if (consumo <= 50) {
                                System.out.println("Consumo muy bajo");
                            }

                        } else if (consumo <= 300) {
                            System.out.println("Consumo medio");

                        } else if (consumo <= 600) {
                            System.out.println("Consumo alto");

                        } else {
                            System.out.println("Consumo muy alto");
                        }
                    }
                }

                System.out.println("Total del grupo: " + sumaGrupo);
            }

            promedio = suma / validos;
            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + suma + " kWh");
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio + " kWh");
            System.out.println("Mayor consumo: " + mayor + " kWh");
            System.out.println("Menor consumo: " + menor + " kWh");

            if (promedio <= 100) {
                System.out.println("Clasificacion final: Bajo");

            } else if (promedio <= 300) {
                System.out.println("Clasificacion final: Medio");

            } else if (promedio <= 600) {
                System.out.println("Clasificacion final: Alto");

            } else {
                System.out.println("Clasificacion final: Muy alto");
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