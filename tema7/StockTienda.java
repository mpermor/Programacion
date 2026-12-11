import java.util.Scanner;

public class StockTienda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[10];
        int[] stock = new int[10];
        double[] precios = new double[10];
        int contadorProductos = 0;
        int opcion;
        do {
            System.out.println("1. Dar de alta un producto nuevo");
            System.out.println("2. Buscar un producto por su nombre");
            System.out.println("3. Modificar stock y precio");
            System.out.println("4. Salir");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.print("Introduce el nombre del producto: ");
                    nombres[contadorProductos] = sc.next();
                    System.out.print("Introduce el precio: ");
                    precios[contadorProductos] = sc.nextDouble();
                    System.out.print("Introduce la cantidad en stock: ");
                    stock[contadorProductos] = sc.nextInt();

                    contadorProductos++;
                    System.out.println("Producto añadido correctamente.");
                    break;
                case 2:
                    
                    break;

                default:
                    break;
            }
        } while (opcion != 4);
        System.out.println();
    }
}
