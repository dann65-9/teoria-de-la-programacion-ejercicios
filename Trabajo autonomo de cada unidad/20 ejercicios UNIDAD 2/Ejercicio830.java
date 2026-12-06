import java.util.Scanner;

public class Ejercicio830 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0, procesado = 0;
        int produccion = 0, categoria = 0, validos = 0, rechazados = 0, rechazadosGrupo = 0, registrosGrupo = 0;
        int totalGeneral = 0, sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 0, mayor = 0, menor = 0;
        int bajasGrupo = 0, mediasGrupo = 0, destacadosGrupo = 0;
        int grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cBaja = 0, cMedia = 0, cAlta = 0, cExcelente = 0, cDestacado = 0, grupoTop = 0, grupoBajo = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 3) {
            System.out.println("\nMENU DE PRODUCCION");
            System.out.println("1. Procesar lote de operarios");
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
                menor = 2001;
                cBaja = 0;
                cMedia = 0;
                cAlta = 0;
                cExcelente = 0;
                cDestacado = 0;
                promedioTop = -1;
                promedioBajo = 2001;

                System.out.print("Ingrese la cantidad de operarios: ");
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
                    menorGrupo = 2001;
                    bajasGrupo = 0;
                    mediasGrupo = 0;
                    destacadosGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            produccion = -1;
                            while (produccion < 10 || produccion > 2000) {
                                System.out.print("Ingrese la produccion (10-2000): ");
                                produccion = sc.nextInt();
                                if (produccion < 10 || produccion > 2000) {
                                    System.out.println("Produccion invalida.");
                                    rechazados++;
                                    rechazadosGrupo++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += produccion;
                            totalGeneral += produccion;

                            if (produccion > mayorGrupo) {
                                mayorGrupo = produccion;
                            }
                            if (produccion < menorGrupo) {
                                menorGrupo = produccion;
                            }
                            if (produccion > mayor) {
                                mayor = produccion;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (produccion < menor) {
                                menor = produccion;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (produccion <= 100) {
                                categoria = 1;
                            }
                            else if (produccion <= 500) {
                                categoria = 2;
                            }
                            else if (produccion <= 1000) {
                                categoria = 3;
                            }
                            else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Clasificacion: Baja");
                                    cBaja++;
                                    bajasGrupo++;
                                    break;
                                case 2:
                                    System.out.println("Clasificacion: Media");
                                    cMedia++;
                                    mediasGrupo++;
                                    break;
                                case 3:
                                    System.out.println("Clasificacion: Alta");
                                    cAlta++;
                                    break;
                                case 4:
                                    System.out.println("Clasificacion: Excelente");
                                    cExcelente++;
                                    break;
                            }

                            if (grupo == 1) {
                                if (categoria <= 2) {
                                    System.out.println("Accion: Supervision requerida (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Accion: Sin observaciones");
                                }
                            }
                            else {
                                if (categoria == 1) {
                                    System.out.println("Accion: Capacitacion");
                                }
                                else if (categoria == 2) {
                                    System.out.println("Accion: Seguimiento");
                                }
                                else {
                                    System.out.println("Accion: Cumple meta");
                                }
                            }

                            if (produccion >= 1800) {
                                System.out.println("Registro especial: operario destacado");
                                cDestacado++;
                                destacadosGrupo++;
                            }
                        }
                    }

                    if (registrosGrupo > 0) {
                        promedioGrupo = (float) sumaGrupo / registrosGrupo;
                        System.out.println("\n-- INFORME PARCIAL DEL GRUPO " + grupo + " --");
                        System.out.println("Registros validos: " + registrosGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                        System.out.println("Total: " + sumaGrupo);
                        System.out.println("Promedio: " + promedioGrupo);
                        System.out.println("Mayor produccion: " + mayorGrupo);
                        System.out.println("Menor produccion: " + menorGrupo);
                        System.out.println("Bajas: " + bajasGrupo);
                        System.out.println("Medias: " + mediasGrupo);
                        System.out.println("Destacados: " + destacadosGrupo);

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
                    System.out.println("Total de produccion: " + totalGeneral);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor produccion: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                    System.out.println("Menor produccion: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                    System.out.println("Bajas: " + cBaja + " (" + (cBaja * 100.0f / validos) + "%)");
                    System.out.println("Medias: " + cMedia + " (" + (cMedia * 100.0f / validos) + "%)");
                    System.out.println("Altas: " + cAlta + " (" + (cAlta * 100.0f / validos) + "%)");
                    System.out.println("Excelentes: " + cExcelente + " (" + (cExcelente * 100.0f / validos) + "%)");
                    System.out.println("Destacados: " + cDestacado + " (" + (cDestacado * 100.0f / validos) + "%)");
                    System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                    System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                    if (promedio <= 100) {
                        System.out.println("Clasificacion final: Baja");
                    }
                    else if (promedio <= 500) {
                        System.out.println("Clasificacion final: Media");
                    }
                    else if (promedio <= 1000) {
                        System.out.println("Clasificacion final: Alta");
                    }
                    else {
                        System.out.println("Clasificacion final: Excelente");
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