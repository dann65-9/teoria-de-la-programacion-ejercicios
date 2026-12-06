import java.util.Scanner;

public class Ejercicio829 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0, procesado = 0;
        int categoria = 0, validos = 0, rechazados = 0, rechazadosGrupo = 0, registrosGrupo = 0;
        int sinFondosGrupo = 0, bajosGrupo = 0, premiumGrupo = 0;
        int grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cSinFondos = 0, cBajo = 0, cMedio = 0, cAlto = 0, cPremium = 0, grupoTop = 0, grupoBajo = 0;
        float saldo = 0, totalGeneral = 0, sumaGrupo = 0, mayorGrupo = 0, menorGrupo = 0, mayor = 0, menor = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 3) {
            System.out.println("\nMENU DE TRANSACCIONES");
            System.out.println("1. Procesar lote de clientes");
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
                menor = 10001;
                cSinFondos = 0;
                cBajo = 0;
                cMedio = 0;
                cAlto = 0;
                cPremium = 0;
                promedioTop = -1;
                promedioBajo = 10001;

                System.out.print("Ingrese la cantidad de clientes: ");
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
                    menorGrupo = 10001;
                    sinFondosGrupo = 0;
                    bajosGrupo = 0;
                    premiumGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            saldo = -1;
                            while (saldo < 0 || saldo > 10000) {
                                System.out.print("Ingrese el saldo (0-10000): ");
                                saldo = sc.nextFloat();
                                if (saldo < 0 || saldo > 10000) {
                                    System.out.println("Saldo invalido.");
                                    rechazados++;
                                    rechazadosGrupo++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += saldo;
                            totalGeneral += saldo;

                            if (saldo > mayorGrupo) {
                                mayorGrupo = saldo;
                            }
                            if (saldo < menorGrupo) {
                                menorGrupo = saldo;
                            }
                            if (saldo > mayor) {
                                mayor = saldo;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (saldo < menor) {
                                menor = saldo;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (saldo == 0) {
                                categoria = 1;
                            }
                            else if (saldo <= 1000) {
                                categoria = 2;
                            }
                            else if (saldo <= 5000) {
                                categoria = 3;
                            }
                            else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Clasificacion: Sin fondos");
                                    cSinFondos++;
                                    sinFondosGrupo++;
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
                                    System.out.println("Operacion: Alerta, revisar cuenta (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Operacion: Aprobada");
                                }
                            }
                            else {
                                if (categoria == 1) {
                                    System.out.println("Operacion: Bloqueada");
                                }
                                else if (categoria == 2) {
                                    System.out.println("Operacion: Aprobada con limite");
                                }
                                else {
                                    System.out.println("Operacion: Aprobada");
                                }
                            }

                            if (saldo >= 9000) {
                                System.out.println("Registro especial: cuenta premium");
                                cPremium++;
                                premiumGrupo++;
                            }
                        }
                    }

                    if (registrosGrupo > 0) {
                        promedioGrupo = sumaGrupo / registrosGrupo;
                        System.out.println("\n-- INFORME PARCIAL DEL GRUPO " + grupo + " --");
                        System.out.println("Registros validos: " + registrosGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                        System.out.println("Total: " + sumaGrupo);
                        System.out.println("Promedio: " + promedioGrupo);
                        System.out.println("Mayor saldo: " + mayorGrupo);
                        System.out.println("Menor saldo: " + menorGrupo);
                        System.out.println("Sin fondos: " + sinFondosGrupo);
                        System.out.println("Bajos: " + bajosGrupo);
                        System.out.println("Premium: " + premiumGrupo);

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
                    promedio = totalGeneral / validos;
                    procesado = 1;
                }
            }

            if (opcion == 1 || opcion == 2) {
                if (procesado == 1) {
                    System.out.println("\n-- INFORME GENERAL --");
                    System.out.println("Total de saldo: " + totalGeneral);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor saldo: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                    System.out.println("Menor saldo: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                    System.out.println("Sin fondos: " + cSinFondos + " (" + (cSinFondos * 100.0f / validos) + "%)");
                    System.out.println("Bajos: " + cBajo + " (" + (cBajo * 100.0f / validos) + "%)");
                    System.out.println("Medios: " + cMedio + " (" + (cMedio * 100.0f / validos) + "%)");
                    System.out.println("Altos: " + cAlto + " (" + (cAlto * 100.0f / validos) + "%)");
                    System.out.println("Premium: " + cPremium + " (" + (cPremium * 100.0f / validos) + "%)");
                    System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                    System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                    if (promedio <= 1000) {
                        System.out.println("Clasificacion final: Bajo");
                    }
                    else if (promedio <= 5000) {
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