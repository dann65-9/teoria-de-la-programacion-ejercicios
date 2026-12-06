import java.util.Scanner;

public class Ejercicio837 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0, procesado = 0;
        int horas = 0, categoria = 0, validos = 0, rechazados = 0, rechazadosGrupo = 0, registrosGrupo = 0;
        int totalGeneral = 0, sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 0, mayor = 0, menor = 0;
        int sinAsistenciaGrupo = 0, bajasGrupo = 0, extrasGrupo = 0;
        int grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cSinAsistencia = 0, cBaja = 0, cMedia = 0, cAlta = 0, cExtra = 0, grupoTop = 0, grupoBajo = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 3) {
            System.out.println("\nMENU DE ASISTENCIA LABORAL");
            System.out.println("1. Procesar lote de trabajadores");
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
                menor = 241;
                cSinAsistencia = 0;
                cBaja = 0;
                cMedia = 0;
                cAlta = 0;
                cExtra = 0;
                promedioTop = -1;
                promedioBajo = 241;

                System.out.print("Ingrese la cantidad de trabajadores: ");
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
                    menorGrupo = 241;
                    sinAsistenciaGrupo = 0;
                    bajasGrupo = 0;
                    extrasGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            horas = -1;
                            while (horas < 0 || horas > 240) {
                                System.out.print("Ingrese las horas trabajadas (0-240): ");
                                horas = sc.nextInt();
                                if (horas < 0 || horas > 240) {
                                    System.out.println("Cantidad de horas invalida.");
                                    rechazados++;
                                    rechazadosGrupo++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += horas;
                            totalGeneral += horas;

                            if (horas > mayorGrupo) {
                                mayorGrupo = horas;
                            }
                            if (horas < menorGrupo) {
                                menorGrupo = horas;
                            }
                            if (horas > mayor) {
                                mayor = horas;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (horas < menor) {
                                menor = horas;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (horas == 0) {
                                categoria = 1;
                            }
                            else if (horas <= 80) {
                                categoria = 2;
                            }
                            else if (horas <= 160) {
                                categoria = 3;
                            }
                            else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Clasificacion: Sin asistencia");
                                    cSinAsistencia++;
                                    sinAsistenciaGrupo++;
                                    break;
                                case 2:
                                    System.out.println("Clasificacion: Baja");
                                    cBaja++;
                                    bajasGrupo++;
                                    break;
                                case 3:
                                    System.out.println("Clasificacion: Media");
                                    cMedia++;
                                    break;
                                case 4:
                                    System.out.println("Clasificacion: Alta");
                                    cAlta++;
                                    break;
                            }

                            if (grupo == 1) {
                                if (categoria <= 2) {
                                    System.out.println("Accion: Revision de asistencia (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Accion: Asistencia normal");
                                }
                            }
                            else {
                                if (categoria == 1) {
                                    System.out.println("Accion: Justificar ausencia");
                                }
                                else if (categoria == 2) {
                                    System.out.println("Accion: Llamado de atencion");
                                }
                                else {
                                    System.out.println("Accion: Asistencia normal");
                                }
                            }

                            if (horas >= 200) {
                                System.out.println("Registro especial: horas extra");
                                cExtra++;
                                extrasGrupo++;
                            }
                        }
                    }

                    if (registrosGrupo > 0) {
                        promedioGrupo = (float) sumaGrupo / registrosGrupo;
                        System.out.println("\n-- INFORME PARCIAL DEL GRUPO " + grupo + " --");
                        System.out.println("Registros validos: " + registrosGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                        System.out.println("Total de horas: " + sumaGrupo);
                        System.out.println("Promedio: " + promedioGrupo);
                        System.out.println("Mayor cantidad de horas: " + mayorGrupo);
                        System.out.println("Menor cantidad de horas: " + menorGrupo);
                        System.out.println("Sin asistencia: " + sinAsistenciaGrupo);
                        System.out.println("Bajas: " + bajasGrupo);
                        System.out.println("Horas extra: " + extrasGrupo);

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
                    System.out.println("Total de horas: " + totalGeneral);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor cantidad de horas: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                    System.out.println("Menor cantidad de horas: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                    System.out.println("Sin asistencia: " + cSinAsistencia + " (" + (cSinAsistencia * 100.0f / validos) + "%)");
                    System.out.println("Bajas: " + cBaja + " (" + (cBaja * 100.0f / validos) + "%)");
                    System.out.println("Medias: " + cMedia + " (" + (cMedia * 100.0f / validos) + "%)");
                    System.out.println("Altas: " + cAlta + " (" + (cAlta * 100.0f / validos) + "%)");
                    System.out.println("Horas extra: " + cExtra + " (" + (cExtra * 100.0f / validos) + "%)");
                    System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                    System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                    if (promedio <= 80) {
                        System.out.println("Clasificacion final: Baja");
                    }
                    else if (promedio <= 160) {
                        System.out.println("Clasificacion final: Media");
                    }
                    else {
                        System.out.println("Clasificacion final: Alta");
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