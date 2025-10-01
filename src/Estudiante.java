import java.util.ArrayList;
import java.util.List;


public class Estudiante {


    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    private List<Materia> materias;



    public Estudiante() {

        materias = new ArrayList<>();

    }



    public Estudiante(String nombre, String apellido, int edad, String carrera, double promedio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.carrera = carrera;
        this.promedio = promedio;
        this.materias = new ArrayList<>();
        
    }

   

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad > 16) {
            this.edad = edad;
        } else {
            System.out.println("ERROR: La edad debe ser mayor a 16.");
        }
    }


    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        } else {
            System.out.println("ERROR: El promedio tiene que estar entre 0 y 10.");
        }
    }
    public String getCarrera() {
        return carrera;
    }
    public void setCarrera(String carrera) {

        this.carrera = carrera;

    }

    public List<Materia> getMaterias() {
         return materias;
    }


    public void agregarMateria(Materia materia) {

        materias.add(materia);

    }

    public void mostrarPromedioPorMateria() {

        System.out.println("📘 Promedios de " + nombre + " " + apellido + ":");
        for (Materia m : materias) {
            System.out.println("- " + m.getNombre() + ": " + m.calcularPromedio());

        }
    }



    
}