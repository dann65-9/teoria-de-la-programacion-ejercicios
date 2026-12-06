import java.util.Scanner;

public class Ejercicio836 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0, procesado = 0;
        int noches = 0, categoria = 0, validos = 0, rechazados = 0, rechazadosGrupo = 0, registrosGrupo = 0;
        int totalGeneral = 0, sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 0, mayor = 0, menor = 0;
        int cortasGrupo = 0, extendidasGrupo = 0, largaEstadiaGrupo = 0;
        int grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cCorta = 0, cMedia = 0, cLarga = 0, cExtendida = 0, cLargaEstadia = 0, grupoTop = 0, grupoBajo = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 3) {
            System.out.println("\nMENU DE RESERVACIONES");
            System.out.println("1. Procesar lote de huespedes");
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
                cCorta = 0;
                cMedia = 0;
                cLarga = 0;
                cExtendida = 0;
                cLargaEstadia = 0;
                promedioTop = -1;
                promedioBajo = 31;

                System.out.print("Ingrese la cantidad de huespedes: ");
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
                    cortasGrupo = 0;
                    extendidasGrupo = 0;
                    largaEstadiaGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            noches = -1;
                            while (noches < 1 || noches > 30) {
                                System.out.print("Ingrese las noches reservadas (1-30): ");
                                noches = sc.nextInt();
                                if (noches < 1 || noches > 30) {
                                    System.out.println("Cantidad de noches invalida.");
                                    rechazados++;
                                    rechazadosGrupo++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += noches;
                            totalGeneral += noches;

                            if (noches > mayorGrupo) {
                                mayorGrupo = noches;
                            }
                            if (noches < menorGrupo) {
                                menorGrupo = noches;
                            }
                            if (noches > mayor) {
                                mayor = noches;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (noches < menor) {
                                menor = noches;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (noches <= 3) {
                                categoria = 1;
                            }
                            else if (noches <= 7) {
                                categoria = 2;
                            }
                            else if (noches <= 14) {
                                categoria = 3;
                            }
                            else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Clasificacion: Corta");
                                    cCorta++;
                                    cortasGrupo++;
                                    break;
                                case 2:
                                    System.out.println("Clasificacion: Media");
                                    cMedia++;
                                    break;
                                case 3:
                                    System.out.println("Clasificacion: Larga");
                                    cLarga++;
                                    break;
                                case 4:
                                    System.out.println("Clasificacion: Extendida");
                                    cExtendida++;
                                    extendidasGrupo++;
                                    break;
                            }

                            if (grupo == 1) {
                                if (categoria >= 3) {
                                    System.out.println("Accion: Confirmar disponibilidad (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Accion: Reserva estandar");
                                }
                            }
                            else {
                                if (categoria == 4) {
                                    System.out.println("Accion: Descuento por larga estadia");
                                }
                                else if (categoria == 3) {
                                    System.out.println("Accion: Confirmar reserva");
                                }
                                else {
                                    System.out.println("Accion: Reserva estandar");
                                }
                            }

                            if (noches >= 21) {
                                System.out.println("Registro especial: huesped de larga estadia");
                                cLargaEstadia++;
                                largaEstadiaGrupo++;
                            }
                        }
                    }

                    if (registrosGrupo > 0) {
                        promedioGrupo = (float) sumaGrupo / registrosGrupo;
                        System.out.println("\n-- INFORME PARCIAL DEL GRUPO " + grupo + " --");
                        System.out.println("Registros validos: " + registrosGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                        System.out.println("Total de noches: " + sumaGrupo);
                        System.out.println("Promedio: " + promedioGrupo);
                        System.out.println("Mayor cantidad de noches: " + mayorGrupo);
                        System.out.println("Menor cantidad de noches: " + menorGrupo);
                        System.out.println("Cortas: " + cortasGrupo);
                        System.out.println("Extendidas: " + extendidasGrupo);
                        System.out.println("Larga estadia: " + largaEstadiaGrupo);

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
                    System.out.println("Total de noches: " + totalGeneral);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor cantidad de noches: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                    System.out.println("Menor cantidad de noches: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                    System.out.println("Cortas: " + cCorta + " (" + (cCorta * 100.0f / validos) + "%)");
                    System.out.println("Medias: " + cMedia + " (" + (cMedia * 100.0f / validos) + "%)");
                    System.out.println("Largas: " + cLarga + " (" + (cLarga * 100.0f / validos) + "%)");
                    System.out.println("Extendidas: " + cExtendida + " (" + (cExtendida * 100.0f / validos) + "%)");
                    System.out.println("Larga estadia: " + cLargaEstadia + " (" + (cLargaEstadia * 100.0f / validos) + "%)");
                    System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                    System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                    if (promedio <= 3) {
                        System.out.println("Clasificacion final: Corta");
                    }
                    else if (promedio <= 7) {
                        System.out.println("Clasificacion final: Media");
                    }
                    else if (promedio <= 14) {
                        System.out.println("Clasificacion final: Larga");
                    }
                    else {
                        System.out.println("Clasificacion final: Extendida");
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