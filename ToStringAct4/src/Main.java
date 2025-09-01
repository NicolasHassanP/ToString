import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Producto> productos = new ArrayList<>();

        Producto producto1 = new Producto("A1B2", "PortaCelular", 2300.0);
        Producto producto2 = new Producto("C3D4", "PortaCable", 1700.0);
        Producto producto3 = new Producto("A1B2", "SwitchRed", 1000.0);

        if (!productos.contains(producto1)) productos.add(producto1);
        if (!productos.contains(producto2)) productos.add(producto2);
        if (!productos.contains(producto3)) productos.add(producto3);

        System.out.println("Lista de productos sin duplicados");
        productos.forEach(System.out::println);

        System.out.println("\nComparacion por referencia producto1==producto3 = " + (producto1 == producto3));
        System.out.println("Comparacion por contenido producto1 equals producto3 = " + producto1.equals(producto3));

    }
}