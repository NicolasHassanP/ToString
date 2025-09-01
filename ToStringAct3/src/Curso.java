import java.util.ArrayList;
import java.util.List;

public class Curso {

    private String nombre;
    private String profesor;
    private List<Estudiante> listaDeEstudiantes;
    private int contadorEstudiantes;

    public Curso(String nombre, String profesor){
        this.nombre = nombre;
        this.profesor = profesor;
        this.listaDeEstudiantes = new ArrayList<>();
        this.contadorEstudiantes = 0;
    }

    public void agregarEstudiante(String nombre, int edad, String carrera){
        contadorEstudiantes++;
        Estudiante estudiante = new Estudiante(contadorEstudiantes, nombre, edad, carrera);
        listaDeEstudiantes.add(estudiante);
    }

    @Override
    public String toString(){
        return "Curso: " + nombre + "\nProfesor: " + profesor + "\nCantidad de alumnos: " + listaDeEstudiantes.size() + "\nEstudiantes: " + listaDeEstudiantes + "\n";
    }
}
