public class Main {
    public static void main(String[] args) {

        Curso curso1 = new Curso("Programacion III", "Cortez");
        curso1.agregarEstudiante("Nicolas", 23, "Programacion");
        curso1.agregarEstudiante("Leandro", 24, "Programacion");
        curso1.agregarEstudiante("Axel", 24, "Programacion");
        curso1.agregarEstudiante("Tomas", 27, "Programacion");
        curso1.agregarEstudiante("Ramiro", 21, "Programacion");

        Curso curso2 = new Curso("Base de Datos II", "Yacomo");
        curso2.agregarEstudiante("Nicolas", 23, "Programacion");
        curso2.agregarEstudiante("Leandro", 24, "Programacion");
        curso2.agregarEstudiante("Axel", 24, "Programacion");
        curso2.agregarEstudiante("Tomas", 27, "Programacion");

        System.out.println(curso1);
        System.out.println(curso2);

    }
}