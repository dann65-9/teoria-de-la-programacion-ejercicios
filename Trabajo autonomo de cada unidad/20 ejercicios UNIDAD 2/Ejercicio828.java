import java.util.Scanner;

public class Ejercicio828 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0, cantidad = 0, grupos = 0, grupo = 0, registro = 0, contador = 0;
        int stock = 0, categoria = 0, validos = 0, rechazados = 0, totalGeneral = 0;
        int sumaGrupo = 0, registrosGrupo = 0, mayorGrupo = 0, menorGrupo = 0;
        int agotadosGrupo = 0, criticosGrupo = 0, especialesGrupo = 0;
        int mayor = 0, menor = 0, grupoMayor = 0, registroMayor = 0, grupoMenor = 0, registroMenor = 0;
        int cAgotado = 0, cCritico = 0, cMedio = 0, cAlto = 0, cSobrestock = 0;
        int grupoTop = 0, grupoBajo = 0;
        float promedioGrupo = 0, promedio = 0, promedioTop = 0, promedioBajo = 0;

        while (opcion != 2) {
            System.out.println("\nMENU DE INVENTARIO");
            System.out.println("1. Procesar lote de productos");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                contador = 0;
                validos = 0;
                rechazados = 0;
                totalGeneral = 0;
                mayor = -1;
                menor = 1001;
                cAgotado = 0;
                cCritico = 0;
                cMedio = 0;
                cAlto = 0;
                cSobrestock = 0;
                promedioTop = -1;
                promedioBajo = 1001;

                System.out.print("Ingrese la cantidad de productos: ");
                cantidad = sc.nextInt();
                while (cantidad <= 0) {
                    System.out.print("Cantidad incorrecta. Ingrese nuevamente: ");
                    cantidad = sc.nextInt();
                }

                grupos = (cantidad + 9) / 10;

                for (grupo = 1; grupo <= grupos; grupo++) {
                    sumaGrupo = 0;
                    registrosGrupo = 0;
                    mayorGrupo = -1;
                    menorGrupo = 1001;
                    agotadosGrupo = 0;
                    criticosGrupo = 0;
                    especialesGrupo = 0;

                    System.out.println("\nGrupo numero: " + grupo);

                    for (registro = 1; registro <= 10; registro++) {
                        if (contador < cantidad) {
                            stock = -1;
                            while (stock < 0 || stock > 1000) {
                                System.out.print("Ingrese el stock (0-1000): ");
                                stock = sc.nextInt();
                                if (stock < 0 || stock > 1000) {
                                    System.out.println("Stock invalido.");
                                    rechazados++;
                                }
                            }
                            contador++;
                            validos++;
                            registrosGrupo++;
                            sumaGrupo += stock;
                            totalGeneral += stock;

                            if (stock > mayorGrupo) {
                                mayorGrupo = stock;
                            }
                            if (stock < menorGrupo) {
                                menorGrupo = stock;
                            }
                            if (stock > mayor) {
                                mayor = stock;
                                grupoMayor = grupo;
                                registroMayor = registro;
                            }
                            if (stock < menor) {
                                menor = stock;
                                grupoMenor = grupo;
                                registroMenor = registro;
                            }

                            if (stock == 0) {
                                categoria = 1;
                            }
                            else if (stock <= 100) {
                                categoria = 2;
                            }
                            else if (stock <= 500) {
                                categoria = 3;
                            }
                            else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Clasificacion: Agotado");
                                    cAgotado++;
                                    agotadosGrupo++;
                                    break;
                                case 2:
                                    System.out.println("Clasificacion: Critico");
                                    cCritico++;
                                    criticosGrupo++;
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
                                    System.out.println("Accion: Reposicion urgente (grupo prioritario)");
                                }
                                else {
                                    System.out.println("Accion: Sin reposicion");
                                }
                            }
                            else {
                                if (categoria == 1) {
                                    System.out.println("Accion: Reposicion normal");
                                }
                                else if (categoria == 2) {
                                    System.out.println("Accion: Monitorear");
                                }
                                else {
                                    System.out.println("Accion: Sin reposicion");
                                }
                            }

                            if (stock >= 900) {
                                System.out.println("Registro especial: sobrestock");
                                cSobrestock++;
                                especialesGrupo++;
                            }
                        }
                    }

                    promedioGrupo = (float) sumaGrupo / registrosGrupo;
                    System.out.println("\n-- INFORME PARCIAL DEL GRUPO " + grupo + " --");
                    System.out.println("Registros: " + registrosGrupo);
                    System.out.println("Total: " + sumaGrupo);
                    System.out.println("Promedio: " + promedioGrupo);
                    System.out.println("Mayor stock: " + mayorGrupo);
                    System.out.println("Menor stock: " + menorGrupo);
                    System.out.println("Agotados: " + agotadosGrupo);
                    System.out.println("Criticos: " + criticosGrupo);
                    System.out.println("Sobrestock: " + especialesGrupo);

                    if (promedioGrupo > promedioTop) {
                        promedioTop = promedioGrupo;
                        grupoTop = grupo;
                    }
                    if (promedioGrupo < promedioBajo) {
                        promedioBajo = promedioGrupo;
                        grupoBajo = grupo;
                    }
                }

                promedio = (float) totalGeneral / validos;
                System.out.println("\n-- INFORME GENERAL --");
                System.out.println("Total de stock: " + totalGeneral);
                System.out.println("Registros validos: " + validos);
                System.out.println("Registros rechazados: " + rechazados);
                System.out.println("Promedio: " + promedio);
                System.out.println("Mayor stock: " + mayor + " (Grupo " + grupoMayor + ", Registro " + registroMayor + ")");
                System.out.println("Menor stock: " + menor + " (Grupo " + grupoMenor + ", Registro " + registroMenor + ")");
                System.out.println("Agotados: " + cAgotado + " (" + (cAgotado * 100.0f / validos) + "%)");
                System.out.println("Criticos: " + cCritico + " (" + (cCritico * 100.0f / validos) + "%)");
                System.out.println("Medios: " + cMedio + " (" + (cMedio * 100.0f / validos) + "%)");
                System.out.println("Altos: " + cAlto + " (" + (cAlto * 100.0f / validos) + "%)");
                System.out.println("Sobrestock: " + cSobrestock + " (" + (cSobrestock * 100.0f / validos) + "%)");
                System.out.println("Grupo con mayor promedio: " + grupoTop + " (" + promedioTop + ")");
                System.out.println("Grupo con menor promedio: " + grupoBajo + " (" + promedioBajo + ")");

                if (promedio <= 100) {
                    System.out.println("Clasificacion final: Critico");
                }
                else if (promedio <= 500) {
                    System.out.println("Clasificacion final: Medio");
                }
                else {
                    System.out.println("Clasificacion final: Alto");
                }
            }
            else if (opcion != 2) {
                System.out.println("Opcion no valida");
            }
        }

        System.out.println("\nGracias por utilizar el sistema");
        sc.close();
    }
}