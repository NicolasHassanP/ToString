public class Estudiante {

    private int id;
    private String nombre;
    private int edad;
    private String carrera;

    public Estudiante(int id, String nombre, int edad, String carrera){
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
    }

    @Override
    public String toString(){
        return "Estudiante" + id + "[nombre= " + nombre + ", edad= " + edad + ", carrera= " + carrera + "]";
    }
}
