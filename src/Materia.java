import java.util.ArrayList;

public class Materia {

    private String nombre;
    private String codigo;
    private int creditos;
    private ArrayList<Double> calificaciones;


    public Materia(){


    }


    public Materia(String nombre, String codigo, int creditos){

        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
        this.calificaciones = new ArrayList<>();
    }


    public void agregarNota(double nota) {

        if (nota >= 0 && nota <= 10) {

            calificaciones.add(nota);
        }
    }

    public double calcularPromedio() {
        if (calificaciones.isEmpty()) return 0;
        double suma = 0;
        for (double n : calificaciones) {
            suma += n;
        }
        return suma / calificaciones.size();
    }

    public void setNombre(String nombre){

        this.nombre = nombre;

    }

    public String getNombre(){

        return this.nombre;
    }
    
    public void setCodigo(String codigo){

        this.codigo = codigo;

    }

    public String getCodigo(){

        return this.codigo;
    }

    public void setCreditos(int creditos){

        this.creditos = creditos;
    }

    public int getCreditos(){

        return this.creditos;
    }

   
}
