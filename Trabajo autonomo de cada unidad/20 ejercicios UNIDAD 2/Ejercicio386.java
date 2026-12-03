import java.util.Scanner;

public class Ejercicio386 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad, grupos, grupo, registro;
        int noches, contador, validos, rechazados;
        int mayor, menor, continuar = 1;
        float suma, sumaGrupo, promedio;

        do {

            System.out.print("Ingrese la cantidad de huespedes: ");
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
            menor = 31;
            grupos = (cantidad + 9) / 10;

            for (grupo = 1; grupo <= grupos; grupo++) {
                sumaGrupo = 0;
                System.out.println("\nGrupo " + grupo);

                for (registro = 1; registro <= 10; registro++) {

                    if (contador < cantidad) {

                        System.out.print("Ingrese las noches reservadas: ");
                        noches = sc.nextInt();

                        while (noches < 1 || noches > 30) {
                            System.out.println("Dato invalido.");
                            System.out.print("Ingrese nuevamente: ");
                            noches = sc.nextInt();
                            rechazados++;
                        }

                        contador++;
                        validos++;

                        suma += noches;
                        sumaGrupo += noches;

                        if (noches > mayor) {
                            mayor = noches;
                        }

                        if (noches < menor) {
                            menor = noches;
                        }

                        if (noches <= 3) {
                            System.out.println("Estancia corta");

                            if (noches == 1) {
                                System.out.println("Reserva de una noche");
                            }

                        } else if (noches <= 7) {
                            System.out.println("Estancia media");

                        } else if (noches <= 15) {
                            System.out.println("Estancia larga");

                        } else {
                            System.out.println("Estancia prolongada");
                        }
                    }
                }

                System.out.println("Total del grupo: " + sumaGrupo);
            }

            promedio = suma / validos;
            System.out.println("\n-- INFORME FINAL --");
            System.out.println("Total procesado: " + suma + " noches");
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio + " noches");
            System.out.println("Mayor estancia: " + mayor + " noches");
            System.out.println("Menor estancia: " + menor + " noches");

            if (promedio <= 3) {
                System.out.println("Clasificacion final: Corta");

            } else if (promedio <= 7) {
                System.out.println("Clasificacion final: Media");

            } else if (promedio <= 15) {
                System.out.println("Clasificacion final: Larga");

            } else {
                System.out.println("Clasificacion final: Prolongada");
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