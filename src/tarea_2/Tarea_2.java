package tarea_2;

import java.util.Scanner;
/**
 *
 * @author uyv31
 */
public class Tarea_2 {

    public static void main(String[] args) {

        ProcesarCompras();
        GestorInventario();
    }

    public static void ProcesarCompras() {
        
            String nombreCliente[] = new String[3];
            double totalCompra[] = new double[3];
            int tipoCliente[] = new int[3];
            boolean cupon[] = new boolean[3];
            int bonificacion[] = new int[3];
            double montOriginal[] = new double[3];

            boolean continuar = false;
            Scanner scan = new Scanner(System.in);

            for (int cliente = 0; cliente < 3; cliente++) {

                String nombre;
                do {
                    System.out.println("Ingrese su nombre");
                    nombre = scan.nextLine();

                } while (!nombre.matches("[a-zA-áéíóúÁÉÍÓÚñÑ ]+"));
                nombreCliente[cliente] = nombre;

                System.out.println("Ingrese el monto total de la compra:");
                montOriginal[cliente] = scan.nextDouble();
                totalCompra[cliente] = montOriginal[cliente];

                System.out.println("Ingrese el tipo de cliente que es (1 = Regular, 2 = Frecuente, 3 = VIP)");
                tipoCliente[cliente] = scan.nextInt();

                System.out.println("Tiene cupon ingrese 1 para si o 2 para no");
                int coupon = scan.nextInt();
                if (coupon == 1) {
                    cupon[cliente] = true;
                } else if (coupon == 2) {
                    cupon[cliente] = false;
                }

                double descuento = 0;
                if (tipoCliente[cliente] == 1) {
                    descuento = 0;
                } else if (tipoCliente[cliente] == 2) {
                    descuento = totalCompra[cliente] * 0.05; // cliente frecuente
                    totalCompra[cliente] = totalCompra[cliente] - descuento;
                } else {
                    descuento = totalCompra[cliente] * 0.10; // cliente regular
                    totalCompra[cliente] = totalCompra[cliente] - descuento;
                }

                if (cupon[cliente] == true) {
                    totalCompra[cliente] -= 1000;
                }

                if (totalCompra[cliente] > 25000) {
                    bonificacion[cliente] = 2000;
                    totalCompra[cliente] = totalCompra[cliente] - bonificacion[cliente];
                    if (totalCompra[cliente] <= 0) {
                        System.out.println("Su compra es gratis");
                    }
                }
                scan.nextLine();
            }

        for (int c = 0; c < 3; c++) {
                
                System.out.println("");
                System.out.println("");
                System.out.println("");
                System.out.println("##### Factura Memotronica #####:\nNombre: "+nombreCliente[c]+"\nMonto original de la compra: "+montOriginal[c]);
                if (tipoCliente[c] == 2) {
                    System.out.println("Usted es cliente frecuente y por eso tiene un 5% de descuento");
                }else if(tipoCliente[c] == 3){
                    System.out.println("Usted es cliente VIP y por eso tiene un 10% de descuento");
                }
                if (cupon[c] == true) {
                    System.out.println("Usted tiene un cupon por lo que se le descuenta ₡1000 de su compra");
                }
                if (bonificacion[c] != 0) {
                    System.out.println("Usted tiene una bonificacion de ₡2000");
                    if (totalCompra[c] <= 0 ) {
                        System.out.println("Su compra es gratis");
                    } 
                }
                System.out.println("El total a pagar es de: ₡"+totalCompra[c]);
            }
            double total = totalCompra[0] + totalCompra[1] + totalCompra[2];

        System.out.println("");
        System.out.println("");

        System.out.println (
        "Total general recaudado: ₡"+total);

            int totalCupones = 0;

        for (int i = 0; i < 3; i++) {
                if (cupon[i]) {
                    totalCupones++;
                }
            }
        System.out.println (
        "Total de clientes con cupon: "+totalCupones);

            int indiceMenor = 0;

        for (int i = 0; i < 3; i++) {
                if (totalCompra[i] < totalCompra[indiceMenor]) {
                    indiceMenor = i;
                }
            }

        System.out.println ("La persona que pago el menor monto es: "+ nombreCliente[indiceMenor]+", pago un total de: ₡"+totalCompra[indiceMenor]);
    }
    
    public static void GestorInventario() {
        
        Scanner scan = new Scanner(System.in);
        
        int codigoProducto[] = new int[3];
        String nombreProducto[] = new String[3];
        double precioUnitario[] = new double[3];
        int stock[] = new int[3];
        int stockInicial[] = new int[3];
        double valorTotal[] = new double[3];
        
        
        for (int producto = 0; producto < 3; producto++) {
            
            boolean diferente = false;
            do {
                System.out.println("Ingrese el codigo del producto");
                codigoProducto[producto] = scan.nextInt();
                for (int codigos = 0; codigos < 3; codigos++) {
                    if (codigoProducto[codigos] != codigoProducto[producto]) {
                        diferente = true;
                    }    
                }
            } while (!diferente);  
            
            scan.nextLine();

            System.out.println("Ingrese el nombre del producto");
            nombreProducto[producto] = scan.nextLine();

            
            System.out.println("Ingrese el precio unitario del producto");
            precioUnitario[producto] = scan.nextDouble();
            
            System.out.println("Ingrese la cantidad del producto en el inventario");
            stock[producto] = scan.nextInt();
            stockInicial[producto] = stock[producto];
            
            valorTotal[producto] = precioUnitario[producto] * stock[producto];
            if (valorTotal[producto] < 500) {
                System.out.println("!! Revisar stock bajo o producto de bajo valor !!");
            }

        }
        
        System.out.println("");

        for (int producto = 0; producto < 3; producto++) {

            System.out.println("\nHubo ventas del producto " + nombreProducto[producto] + "? (1 = Si, 2 = No)");
            int respuesta = scan.nextInt();

            if (respuesta == 1) {
                System.out.println("Ingrese la cantidad vendida:");
                int cantidadVendida = scan.nextInt();

                if (cantidadVendida > stock[producto]) {
                    System.out.println("No hay suficiente stock. Disponible: " + stock[producto]);
                } else {
                    // actualizar inventario
                    stock[producto] -= cantidadVendida;
                    valorTotal[producto] = stock[producto] * precioUnitario[producto];

                    System.out.println("Venta registrada con exito.");
                    System.out.println("Cantidad vendida: " + cantidadVendida);
                    System.out.println("Stock restante: " + stock[producto]);
                    System.out.println("Valor total actualizado en inventario: ₡" + valorTotal[producto]);
                }
            }
        }
        
        double sumaTotalInventario = 0;
        int indiceMayorValor = 0;

        for (int producto = 0; producto < 3; producto++) {
            System.out.println("Codigo: " + codigoProducto[producto]);
            System.out.println("Nombre: " + nombreProducto[producto]);
            System.out.println("Stock inicial: " + stockInicial[producto]);
            System.out.println("Stock final: " + stock[producto]);
            System.out.println("Valor total en inventario: ₡" + valorTotal[producto]);
            System.out.println("-------------------------------");

            sumaTotalInventario += valorTotal[producto];

            if (valorTotal[producto] > valorTotal[indiceMayorValor]) {
                indiceMayorValor = producto;
            }
        }

        System.out.println("\nProducto con mayor valor en inventario:");
        System.out.println("Codigo: " + codigoProducto[indiceMayorValor]);
        System.out.println("Nombre: " + nombreProducto[indiceMayorValor]);
        System.out.println("Valor del inventario: ₡" + valorTotal[indiceMayorValor]);

        System.out.println("\nSuma total del valor de inventario de la tienda: ₡" + sumaTotalInventario);
    }
}

