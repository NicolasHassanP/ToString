import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<Producto> productos = new HashSet<>();

        Producto producto1 = new Producto("A1B2", "PortaCelular", 2300.0);
        Producto producto2 = new Producto("C3D4", "PortaCable", 1700.0);
        Producto producto3 = new Producto("A1B2", "SwitchRed", 1000.0);
        Producto producto4 = new Producto("E5F6", "SwitchBlue", 1300.0);
        Producto producto5 = new Producto("E5F6", "SwitchBrown", 1700.0);

        productos.add(producto1);
        productos.add(producto2);
        productos.add(producto3);
        productos.add(producto4);
        productos.add(producto5);

        System.out.println("Productos en HashSet sin duplicados: ");
        productos.forEach(System.out::println);

        System.out.println("\nCantidad de productos en HashSet: " + productos.size());

    }
}