import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Estudiante> lista = new ArrayList<>();
        lista.add(new Estudiante("Nicolas", 23, "Programación"));
        lista.add(new Estudiante("Leandro", 24, "Arquitectura"));
        lista.add(new Estudiante("Axel", 22, "Ingles"));

        System.out.println(lista);
    }
}