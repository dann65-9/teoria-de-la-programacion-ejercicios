import java.util.Scanner;

public class CafeteriaApe10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int clientes = 0, i = 0, producto = 0, cantidad = 0;
        String nombre = "";
        float precio = 0, valor = 0, total = 0;

        System.out.print("Ingrese la cantidad de clientes: ");
        clientes = sc.nextInt();
        while (clientes <= 0) {
            System.out.print("Cantidad incorrecta. Ingrese nuevamente: ");
            clientes = sc.nextInt();
        }
        sc.nextLine();

        for (i = 1; i <= clientes; i++) {
            System.out.println("\nCliente numero: " + i);
            System.out.print("Ingrese el nombre: ");
            nombre = sc.nextLine().trim();

            producto = 0;
            while (producto < 1 || producto > 3) {
                System.out.print("Tipo de producto (1=Cafe, 2=Sandwich, 3=Jugo natural): ");
                producto = sc.nextInt();
                if (producto < 1 || producto > 3) {
                    System.out.println("Error: producto invalido.");
                }
            }

            cantidad = 0;
            while (cantidad < 1) {
                System.out.print("Ingrese la cantidad de productos: ");
                cantidad = sc.nextInt();
                if (cantidad < 1) {
                    System.out.println("Error: cantidad invalida.");
                }
            }
            sc.nextLine();

            if (producto == 1) {
                precio = 1.50f;
            }
            else if (producto == 2) {
                precio = 2.50f;
            }
            else {
                precio = 2.00f;
            }

            valor = precio * cantidad;
            total += valor;
            System.out.println(nombre + ", valor a pagar: $" + valor);
        }

        System.out.println("\nTotal recaudado: $" + total);

        sc.close();
    }
}