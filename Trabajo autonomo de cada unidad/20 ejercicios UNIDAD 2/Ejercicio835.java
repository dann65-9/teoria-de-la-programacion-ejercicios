import java.util.Scanner;

public class Ejercicio835 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0, procesado = 0;
        int puntos = 0, categoria = 0, validos = 0, rechazados = 0, rechazadosGrupo = 0, registrosGrupo = 0;
        int totalGeneral = 0, sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 0, mayor = 0, menor = 0;
        int sinPuntosGrupo = 0, bajosGrupo = 0, destacadosGrupo = 0;
        int grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cSinPuntos = 0, cBajo = 0, cMedio = 0, cAlto = 0, cDestacado = 0, grupoTop = 0, grupoBajo = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 3) {
            System.out.println("\nMENU DE DESEMPENO DEPORTIVO");
            System.out.println("1. Procesar lote de participantes");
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
                cSinPuntos = 0;
                cBajo = 0;
                cMedio = 0;
                cAlto = 0;
                cDestacado = 0;
                promedioTop = -1;
                promedioBajo = 501;

                System.out.print("Ingrese la cantidad de participantes: ");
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
                    sinPuntosGrupo = 0;
                    bajosGrupo = 0;
                    destacadosGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            puntos = -1;
                            while (puntos < 0 || puntos > 500) {
                                System.out.print("Ingrese la puntuacion (0-500): ");
                                puntos = sc.nextInt();
                                if (puntos < 0 || puntos > 500) {
                                    System.out.println("Puntuacion invalida.");
                                    rechazados++;
                                    rechazadosGrupo++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += puntos;
                            totalGeneral += puntos;

                            if (puntos > mayorGrupo) {
                                mayorGrupo = puntos;
                            }
                            if (puntos < menorGrupo) {
                                menorGrupo = puntos;
                            }
                            if (puntos > mayor) {
                                mayor = puntos;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (puntos < menor) {
                                menor = puntos;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (puntos == 0) {
                                categoria = 1;
                            }
                            else if (puntos <= 100) {
                                categoria = 2;
                            }
                            else if (puntos <= 300) {
                                categoria = 3;
                            }
                            else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Clasificacion: Sin puntaje");
                                    cSinPuntos++;
                                    sinPuntosGrupo++;
                                    break;
                                case 2:
                                    System.out.println("Clasificacion: Bajo");
                                    cBajo++;
                                    bajosGrupo++;
                                    break;
                                case 3:
                                    System.out.println("Clasificacion: Medio");
                                    cMedio++;
                                    break;
                                case 4:
                                    System.out.println("Clasificacion: Alto");
                                    cAlto++;
                                    break;
                            }

                            if (grupo == 1) {
                                if (categoria <= 2) {
                                    System.out.println("Accion: Plan de mejora (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Accion: Sin observaciones");
                                }
                            }
                            else {
                                if (categoria == 1) {
                                    System.out.println("Accion: Revisar participacion");
                                }
                                else if (categoria == 2) {
                                    System.out.println("Accion: Entrenamiento adicional");
                                }
                                else {
                                    System.out.println("Accion: Buen desempeno");
                                }
                            }

                            if (puntos >= 450) {
                                System.out.println("Registro especial: participante destacado");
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
                        System.out.println("Total de puntos: " + sumaGrupo);
                        System.out.println("Promedio: " + promedioGrupo);
                        System.out.println("Mayor puntuacion: " + mayorGrupo);
                        System.out.println("Menor puntuacion: " + menorGrupo);
                        System.out.println("Sin puntaje: " + sinPuntosGrupo);
                        System.out.println("Bajos: " + bajosGrupo);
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
                    System.out.println("Total de puntos: " + totalGeneral);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor puntuacion: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                    System.out.println("Menor puntuacion: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                    System.out.println("Sin puntaje: " + cSinPuntos + " (" + (cSinPuntos * 100.0f / validos) + "%)");
                    System.out.println("Bajos: " + cBajo + " (" + (cBajo * 100.0f / validos) + "%)");
                    System.out.println("Medios: " + cMedio + " (" + (cMedio * 100.0f / validos) + "%)");
                    System.out.println("Altos: " + cAlto + " (" + (cAlto * 100.0f / validos) + "%)");
                    System.out.println("Destacados: " + cDestacado + " (" + (cDestacado * 100.0f / validos) + "%)");
                    System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                    System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                    if (promedio <= 100) {
                        System.out.println("Clasificacion final: Bajo");
                    }
                    else if (promedio <= 300) {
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