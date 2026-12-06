import java.util.Scanner;

public class Ejercicio832 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0, procesado = 0;
        int libros = 0, categoria = 0, validos = 0, rechazados = 0, rechazadosGrupo = 0, registrosGrupo = 0;
        int totalGeneral = 0, sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 0, mayor = 0, menor = 0;
        int sinPrestamosGrupo = 0, altosGrupo = 0, frecuentesGrupo = 0;
        int grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cSinPrestamos = 0, cBajo = 0, cMedio = 0, cAlto = 0, cFrecuente = 0, grupoTop = 0, grupoBajo = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 3) {
            System.out.println("\nMENU DE PRESTAMOS");
            System.out.println("1. Procesar lote de lectores");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                contador = 0;
                validos = 0;
                rechazados = 0;
                totalGeneral = 0;
                mayor = -1;
                menor = 31;
                cSinPrestamos = 0;
                cBajo = 0;
                cMedio = 0;
                cAlto = 0;
                cFrecuente = 0;
                promedioTop = -1;
                promedioBajo = 31;

                System.out.print("Ingrese la cantidad de lectores: ");
                cantidad = sc.nextInt();
                while (cantidad <= 0) {
                    System.out.print("Cantidad incorrecta. Ingrese nuevamente: ");
                    cantidad = sc.nextInt();
                }

                grupos = (cantidad + 9) / 10;

                for (grupo = 1; grupo <= grupos; grupo++) {
                    sumaGrupo = 0;
                    registrosGrupo = 0;
                    rechazadosGrupo = 0;
                    mayorGrupo = -1;
                    menorGrupo = 31;
                    sinPrestamosGrupo = 0;
                    altosGrupo = 0;
                    frecuentesGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            libros = -1;
                            while (libros < 0 || libros > 30) {
                                System.out.print("Ingrese los libros prestados (0-30): ");
                                libros = sc.nextInt();
                                if (libros < 0 || libros > 30) {
                                    System.out.println("Cantidad de libros invalida.");
                                    rechazados++;
                                    rechazadosGrupo++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += libros;
                            totalGeneral += libros;

                            if (libros > mayorGrupo) {
                                mayorGrupo = libros;
                            }
                            if (libros < menorGrupo) {
                                menorGrupo = libros;
                            }
                            if (libros > mayor) {
                                mayor = libros;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (libros < menor) {
                                menor = libros;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (libros == 0) {
                                categoria = 1;
                            }
                            else if (libros <= 5) {
                                categoria = 2;
                            }
                            else if (libros <= 15) {
                                categoria = 3;
                            }
                            else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Clasificacion: Sin prestamos");
                                    cSinPrestamos++;
                                    sinPrestamosGrupo++;
                                    break;
                                case 2:
                                    System.out.println("Clasificacion: Bajo");
                                    cBajo++;
                                    break;
                                case 3:
                                    System.out.println("Clasificacion: Medio");
                                    cMedio++;
                                    break;
                                case 4:
                                    System.out.println("Clasificacion: Alto");
                                    cAlto++;
                                    altosGrupo++;
                                    break;
                            }

                            if (grupo == 1) {
                                if (categoria == 4) {
                                    System.out.println("Accion: Revisar limite de prestamos (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Accion: Sin observaciones");
                                }
                            }
                            else {
                                if (categoria == 4) {
                                    System.out.println("Accion: Prestamo restringido");
                                }
                                else if (categoria == 1) {
                                    System.out.println("Accion: Invitar a usar la biblioteca");
                                }
                                else {
                                    System.out.println("Accion: Prestamo normal");
                                }
                            }

                            if (libros >= 25) {
                                System.out.println("Registro especial: lector frecuente");
                                cFrecuente++;
                                frecuentesGrupo++;
                            }
                        }
                    }

                    if (registrosGrupo > 0) {
                        promedioGrupo = (float) sumaGrupo / registrosGrupo;
                        System.out.println("\n-- INFORME PARCIAL DEL GRUPO " + grupo + " --");
                        System.out.println("Registros validos: " + registrosGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                        System.out.println("Total de libros: " + sumaGrupo);
                        System.out.println("Promedio: " + promedioGrupo);
                        System.out.println("Mayor cantidad: " + mayorGrupo);
                        System.out.println("Menor cantidad: " + menorGrupo);
                        System.out.println("Sin prestamos: " + sinPrestamosGrupo);
                        System.out.println("Altos: " + altosGrupo);
                        System.out.println("Lectores frecuentes: " + frecuentesGrupo);

                        if (promedioGrupo > promedioTop) {
                            promedioTop = promedioGrupo;
                            grupoTop = grupo;
                        }
                        if (promedioGrupo < promedioBajo) {
                            promedioBajo = promedioGrupo;
                            grupoBajo = grupo;
                        }
                    }
                }

                if (validos > 0) {
                    promedio = (float) totalGeneral / validos;
                    procesado = 1;
                }
            }

            if (opcion == 1 || opcion == 2) {
                if (procesado == 1) {
                    System.out.println("\n-- INFORME GENERAL --");
                    System.out.println("Total de libros: " + totalGeneral);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor cantidad: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                    System.out.println("Menor cantidad: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                    System.out.println("Sin prestamos: " + cSinPrestamos + " (" + (cSinPrestamos * 100.0f / validos) + "%)");
                    System.out.println("Bajos: " + cBajo + " (" + (cBajo * 100.0f / validos) + "%)");
                    System.out.println("Medios: " + cMedio + " (" + (cMedio * 100.0f / validos) + "%)");
                    System.out.println("Altos: " + cAlto + " (" + (cAlto * 100.0f / validos) + "%)");
                    System.out.println("Lectores frecuentes: " + cFrecuente + " (" + (cFrecuente * 100.0f / validos) + "%)");
                    System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                    System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                    if (promedio <= 5) {
                        System.out.println("Clasificacion final: Bajo");
                    }
                    else if (promedio <= 15) {
                        System.out.println("Clasificacion final: Medio");
                    }
                    else {
                        System.out.println("Clasificacion final: Alto");
                    }
                }
                else {
                    System.out.println("Error: No hay resultados para consultar");
                }
            }
            else if (opcion != 3) {
                System.out.println("Opcion no valida");
            }
        }

        System.out.println("\nGracias por utilizar el sistema");
        sc.close();
    }
}