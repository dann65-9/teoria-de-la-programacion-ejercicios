import java.util.Scanner;

public class Ejercicio833 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0, procesado = 0;
        int consumo = 0, categoria = 0, validos = 0, rechazados = 0, rechazadosGrupo = 0, registrosGrupo = 0;
        int totalGeneral = 0, sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 0, mayor = 0, menor = 0;
        int bajosGrupo = 0, muyAltosGrupo = 0, criticosGrupo = 0;
        int grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cBajo = 0, cMedio = 0, cAlto = 0, cMuyAlto = 0, cCritico = 0, grupoTop = 0, grupoBajo = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 3) {
            System.out.println("\nMENU DE CONSUMO ENERGETICO");
            System.out.println("1. Procesar lote de medidores");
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
                menor = 1001;
                cBajo = 0;
                cMedio = 0;
                cAlto = 0;
                cMuyAlto = 0;
                cCritico = 0;
                promedioTop = -1;
                promedioBajo = 1001;

                System.out.print("Ingrese la cantidad de medidores: ");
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
                    menorGrupo = 1001;
                    bajosGrupo = 0;
                    muyAltosGrupo = 0;
                    criticosGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            consumo = -1;
                            while (consumo < 1 || consumo > 1000) {
                                System.out.print("Ingrese el consumo en kWh (1-1000): ");
                                consumo = sc.nextInt();
                                if (consumo < 1 || consumo > 1000) {
                                    System.out.println("Consumo invalido.");
                                    rechazados++;
                                    rechazadosGrupo++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += consumo;
                            totalGeneral += consumo;

                            if (consumo > mayorGrupo) {
                                mayorGrupo = consumo;
                            }
                            if (consumo < menorGrupo) {
                                menorGrupo = consumo;
                            }
                            if (consumo > mayor) {
                                mayor = consumo;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (consumo < menor) {
                                menor = consumo;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (consumo <= 100) {
                                categoria = 1;
                            }
                            else if (consumo <= 300) {
                                categoria = 2;
                            }
                            else if (consumo <= 600) {
                                categoria = 3;
                            }
                            else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Clasificacion: Bajo");
                                    cBajo++;
                                    bajosGrupo++;
                                    break;
                                case 2:
                                    System.out.println("Clasificacion: Medio");
                                    cMedio++;
                                    break;
                                case 3:
                                    System.out.println("Clasificacion: Alto");
                                    cAlto++;
                                    break;
                                case 4:
                                    System.out.println("Clasificacion: Muy alto");
                                    cMuyAlto++;
                                    muyAltosGrupo++;
                                    break;
                            }

                            if (grupo == 1) {
                                if (categoria >= 3) {
                                    System.out.println("Accion: Alerta de ahorro (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Accion: Sin observaciones");
                                }
                            }
                            else {
                                if (categoria == 4) {
                                    System.out.println("Accion: Inspeccion del medidor");
                                }
                                else if (categoria == 3) {
                                    System.out.println("Accion: Recomendar ahorro");
                                }
                                else {
                                    System.out.println("Accion: Consumo normal");
                                }
                            }

                            if (consumo >= 900) {
                                System.out.println("Registro especial: consumo critico");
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
                        System.out.println("Total kWh: " + sumaGrupo);
                        System.out.println("Promedio: " + promedioGrupo);
                        System.out.println("Mayor consumo: " + mayorGrupo);
                        System.out.println("Menor consumo: " + menorGrupo);
                        System.out.println("Bajos: " + bajosGrupo);
                        System.out.println("Muy altos: " + muyAltosGrupo);
                        System.out.println("Consumos criticos: " + criticosGrupo);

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
                    System.out.println("Total kWh: " + totalGeneral);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor consumo: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                    System.out.println("Menor consumo: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                    System.out.println("Bajos: " + cBajo + " (" + (cBajo * 100.0f / validos) + "%)");
                    System.out.println("Medios: " + cMedio + " (" + (cMedio * 100.0f / validos) + "%)");
                    System.out.println("Altos: " + cAlto + " (" + (cAlto * 100.0f / validos) + "%)");
                    System.out.println("Muy altos: " + cMuyAlto + " (" + (cMuyAlto * 100.0f / validos) + "%)");
                    System.out.println("Consumos criticos: " + cCritico + " (" + (cCritico * 100.0f / validos) + "%)");
                    System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                    System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                    if (promedio <= 100) {
                        System.out.println("Clasificacion final: Bajo");
                    }
                    else if (promedio <= 300) {
                        System.out.println("Clasificacion final: Medio");
                    }
                    else if (promedio <= 600) {
                        System.out.println("Clasificacion final: Alto");
                    }
                    else {
                        System.out.println("Clasificacion final: Muy alto");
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