import java.util.Scanner;

public class Ejercicio831 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0, procesado = 0;
        int distancia = 0, categoria = 0, validos = 0, rechazados = 0, rechazadosGrupo = 0, registrosGrupo = 0;
        int totalGeneral = 0, sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 0, mayor = 0, menor = 0;
        int cortasGrupo = 0, muyLargasGrupo = 0, extremosGrupo = 0;
        int grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cCorta = 0, cMedia = 0, cLarga = 0, cMuyLarga = 0, cExtremo = 0, grupoTop = 0, grupoBajo = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 3) {
            System.out.println("\nMENU DE VIAJES");
            System.out.println("1. Procesar lote de conductores");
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
                menor = 501;
                cCorta = 0;
                cMedia = 0;
                cLarga = 0;
                cMuyLarga = 0;
                cExtremo = 0;
                promedioTop = -1;
                promedioBajo = 501;

                System.out.print("Ingrese la cantidad de conductores: ");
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
                    menorGrupo = 501;
                    cortasGrupo = 0;
                    muyLargasGrupo = 0;
                    extremosGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            distancia = -1;
                            while (distancia < 1 || distancia > 500) {
                                System.out.print("Ingrese la distancia en km (1-500): ");
                                distancia = sc.nextInt();
                                if (distancia < 1 || distancia > 500) {
                                    System.out.println("Distancia invalida.");
                                    rechazados++;
                                    rechazadosGrupo++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += distancia;
                            totalGeneral += distancia;

                            if (distancia > mayorGrupo) {
                                mayorGrupo = distancia;
                            }
                            if (distancia < menorGrupo) {
                                menorGrupo = distancia;
                            }
                            if (distancia > mayor) {
                                mayor = distancia;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (distancia < menor) {
                                menor = distancia;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (distancia <= 50) {
                                categoria = 1;
                            }
                            else if (distancia <= 150) {
                                categoria = 2;
                            }
                            else if (distancia <= 300) {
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
                                    System.out.println("Clasificacion: Muy larga");
                                    cMuyLarga++;
                                    muyLargasGrupo++;
                                    break;
                            }

                            if (grupo == 1) {
                                if (categoria >= 3) {
                                    System.out.println("Accion: Descanso obligatorio (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Accion: Sin observaciones");
                                }
                            }
                            else {
                                if (categoria == 4) {
                                    System.out.println("Accion: Descanso obligatorio");
                                }
                                else if (categoria == 3) {
                                    System.out.println("Accion: Control de combustible");
                                }
                                else {
                                    System.out.println("Accion: Viaje normal");
                                }
                            }

                            if (distancia >= 450) {
                                System.out.println("Registro especial: ruta extrema");
                                cExtremo++;
                                extremosGrupo++;
                            }
                        }
                    }

                    if (registrosGrupo > 0) {
                        promedioGrupo = (float) sumaGrupo / registrosGrupo;
                        System.out.println("\n-- INFORME PARCIAL DEL GRUPO " + grupo + " --");
                        System.out.println("Registros validos: " + registrosGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                        System.out.println("Total km: " + sumaGrupo);
                        System.out.println("Promedio: " + promedioGrupo);
                        System.out.println("Mayor distancia: " + mayorGrupo);
                        System.out.println("Menor distancia: " + menorGrupo);
                        System.out.println("Cortas: " + cortasGrupo);
                        System.out.println("Muy largas: " + muyLargasGrupo);
                        System.out.println("Rutas extremas: " + extremosGrupo);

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
                    System.out.println("Total de km: " + totalGeneral);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor distancia: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                    System.out.println("Menor distancia: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                    System.out.println("Cortas: " + cCorta + " (" + (cCorta * 100.0f / validos) + "%)");
                    System.out.println("Medias: " + cMedia + " (" + (cMedia * 100.0f / validos) + "%)");
                    System.out.println("Largas: " + cLarga + " (" + (cLarga * 100.0f / validos) + "%)");
                    System.out.println("Muy largas: " + cMuyLarga + " (" + (cMuyLarga * 100.0f / validos) + "%)");
                    System.out.println("Rutas extremas: " + cExtremo + " (" + (cExtremo * 100.0f / validos) + "%)");
                    System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                    System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                    if (promedio <= 50) {
                        System.out.println("Clasificacion final: Corta");
                    }
                    else if (promedio <= 150) {
                        System.out.println("Clasificacion final: Media");
                    }
                    else if (promedio <= 300) {
                        System.out.println("Clasificacion final: Larga");
                    }
                    else {
                        System.out.println("Clasificacion final: Muy larga");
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