import java.util.Scanner;

public class Ejercicio834 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0, procesado = 0;
        int prioridad = 0, categoria = 0, validos = 0, rechazados = 0, rechazadosGrupo = 0, registrosGrupo = 0;
        int totalGeneral = 0, sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 0, mayor = 0, menor = 0;
        int bajasGrupo = 0, urgentesGrupo = 0, criticosGrupo = 0;
        int grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cBaja = 0, cMedia = 0, cAlta = 0, cUrgente = 0, cCritico = 0, grupoTop = 0, grupoBajo = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 3) {
            System.out.println("\nMENU DE REGISTROS MEDICOS");
            System.out.println("1. Procesar lote de pacientes");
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
                menor = 101;
                cBaja = 0;
                cMedia = 0;
                cAlta = 0;
                cUrgente = 0;
                cCritico = 0;
                promedioTop = -1;
                promedioBajo = 101;

                System.out.print("Ingrese la cantidad de pacientes: ");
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
                    menorGrupo = 101;
                    bajasGrupo = 0;
                    urgentesGrupo = 0;
                    criticosGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            prioridad = -1;
                            while (prioridad < 1 || prioridad > 100) {
                                System.out.print("Ingrese el nivel de prioridad (1-100): ");
                                prioridad = sc.nextInt();
                                if (prioridad < 1 || prioridad > 100) {
                                    System.out.println("Prioridad invalida.");
                                    rechazados++;
                                    rechazadosGrupo++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += prioridad;
                            totalGeneral += prioridad;

                            if (prioridad > mayorGrupo) {
                                mayorGrupo = prioridad;
                            }
                            if (prioridad < menorGrupo) {
                                menorGrupo = prioridad;
                            }
                            if (prioridad > mayor) {
                                mayor = prioridad;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (prioridad < menor) {
                                menor = prioridad;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (prioridad <= 25) {
                                categoria = 1;
                            }
                            else if (prioridad <= 50) {
                                categoria = 2;
                            }
                            else if (prioridad <= 75) {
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
                                    break;
                                case 3:
                                    System.out.println("Clasificacion: Alta");
                                    cAlta++;
                                    break;
                                case 4:
                                    System.out.println("Clasificacion: Urgente");
                                    cUrgente++;
                                    urgentesGrupo++;
                                    break;
                            }

                            if (grupo == 1) {
                                if (categoria >= 3) {
                                    System.out.println("Accion: Atencion inmediata (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Accion: Consulta programada");
                                }
                            }
                            else {
                                if (categoria == 4) {
                                    System.out.println("Accion: Atencion inmediata");
                                }
                                else if (categoria == 3) {
                                    System.out.println("Accion: Atencion en el dia");
                                }
                                else {
                                    System.out.println("Accion: Consulta programada");
                                }
                            }

                            if (prioridad >= 90) {
                                System.out.println("Registro especial: caso critico");
                                cCritico++;
                                criticosGrupo++;
                            }
                        }
                    }

                    if (registrosGrupo > 0) {
                        promedioGrupo = (float) sumaGrupo / registrosGrupo;
                        System.out.println("\n-- INFORME PARCIAL DEL GRUPO " + grupo + " --");
                        System.out.println("Registros validos: " + registrosGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                        System.out.println("Total de puntos: " + sumaGrupo);
                        System.out.println("Promedio: " + promedioGrupo);
                        System.out.println("Mayor prioridad: " + mayorGrupo);
                        System.out.println("Menor prioridad: " + menorGrupo);
                        System.out.println("Bajas: " + bajasGrupo);
                        System.out.println("Urgentes: " + urgentesGrupo);
                        System.out.println("Casos criticos: " + criticosGrupo);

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
                    System.out.println("Total de puntos: " + totalGeneral);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor prioridad: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                    System.out.println("Menor prioridad: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                    System.out.println("Bajas: " + cBaja + " (" + (cBaja * 100.0f / validos) + "%)");
                    System.out.println("Medias: " + cMedia + " (" + (cMedia * 100.0f / validos) + "%)");
                    System.out.println("Altas: " + cAlta + " (" + (cAlta * 100.0f / validos) + "%)");
                    System.out.println("Urgentes: " + cUrgente + " (" + (cUrgente * 100.0f / validos) + "%)");
                    System.out.println("Casos criticos: " + cCritico + " (" + (cCritico * 100.0f / validos) + "%)");
                    System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                    System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                    if (promedio <= 25) {
                        System.out.println("Clasificacion final: Baja");
                    }
                    else if (promedio <= 50) {
                        System.out.println("Clasificacion final: Media");
                    }
                    else if (promedio <= 75) {
                        System.out.println("Clasificacion final: Alta");
                    }
                    else {
                        System.out.println("Clasificacion final: Urgente");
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