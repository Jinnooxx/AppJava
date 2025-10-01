import java.util.List;
import java.util.ArrayList;


public class Carrera {
    private int Id;
    private String nombre;
    private List<Estudiante> estudiantes;
    private List<Materia> materias;
    

    public Carrera() {

        this.estudiantes = new ArrayList<>();
        this.materias = new ArrayList<>();

    }

    public Carrera(int id, String nombre) {

        this.Id = id; 
        this.nombre = nombre;
        this.estudiantes = new ArrayList<>();
        this.materias = new ArrayList<>();
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Estudiante> getEstudiantes() {

        return estudiantes;
    }

    

    public List<Materia> getMaterias() {
        return materias;
    }

    

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        this.Id = id;
    }

    public void agregarEstudiante(Estudiante e) {

        estudiantes.add(e);
    }

    public void agregarMateria(Materia m) {

        materias.add(m);

    }


    public void listarEstudiantes() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes en la carrera.");
        } else {
            System.out.println("Estudiantes de la carrera " + nombre + ":");
            for (Estudiante e : estudiantes) {
                System.out.println("- " + e.getNombre());
            }
        }
    }

    public Estudiante buscarEstudiante(String nombre) {
        for (Estudiante e : estudiantes) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e; 
            }
        }
        return null; 
    }

}


