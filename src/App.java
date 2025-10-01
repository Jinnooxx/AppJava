
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {


        Scanner sc = new Scanner(System.in);
        Carrera carrera = null; 
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Crear carrera");
            System.out.println("2. Agregar estudiante");
            System.out.println("3. Agregar materias y notas a un estudiante");
            System.out.println("4. Mostrar promedio de un estudiante");
            System.out.println("5. Listar todos los estudiantes");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre de la carrera: ");
                    String nombreCarrera = sc.nextLine();
                    carrera = new Carrera();
                    carrera.setNombre(nombreCarrera);
                    System.out.println("Carrera creada exitosamente.");
                    break;

                case 2:
                    if (carrera == null) {
                        System.out.println("Primero cree la carrera.");
                        break;
                    }
                    System.out.print("Nombre del estudiante: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Carrera del estudiante: ");
                    String nombreCarr = sc.nextLine();

                    Estudiante e = new Estudiante(nombre, apellido, edad, nombreCarr, 0);
                    carrera.agregarEstudiante(e);
                    System.out.println("Estudiante agregado.");
                    break;

                case 3:
                    if (carrera == null || carrera.getEstudiantes().isEmpty()) {
                        System.out.println("Primero agregue estudiantes.");
                        break;
                    }
                    System.out.print("Ingrese el nombre del estudiante: ");
                    String buscarNombre = sc.nextLine();
                    Estudiante est = carrera.buscarEstudiante(buscarNombre);
                    if (est == null) {
                        System.out.println("Estudiante no encontrado.");
                        break;
                    }

                    System.out.print("Nombre de la materia: ");
                    String nombreMat = sc.nextLine();
                    System.out.print("Código de la materia: ");
                    String codigo = sc.nextLine();
                    System.out.print("Créditos: ");
                    int creditos = sc.nextInt();
                    sc.nextLine();

                    Materia materia = new Materia(nombreMat, codigo, creditos);

                    System.out.print("¿Cuántas notas desea ingresar para esta materia? ");
                    int cantNotas = sc.nextInt();
                    for (int i = 0; i < cantNotas; i++) {
                        System.out.print("Nota " + (i + 1) + ": ");
                        double nota = sc.nextDouble();
                        materia.agregarNota(nota);
                    }
                    sc.nextLine(); 

                    est.agregarMateria(materia);
                    System.out.println("Materia agregada al estudiante.");
                    break;



                case 4: 
                    if (carrera == null || carrera.getEstudiantes().isEmpty()) {
                    System.out.println("Primero agregue estudiantes.");
                    break;
                    }
                    System.out.print("Nombre del estudiante: ");
                    String nombreEst = sc.nextLine();
                    Estudiante estProm = carrera.buscarEstudiante(nombreEst);
                    if (estProm == null) {
                    System.out.println("Estudiante no encontrado.");
                    break;
                    }

                    estProm.mostrarPromedioPorMateria();

                    double suma = 0;
                    int contador = 0;
                    for (Materia m : estProm.getMaterias()) {
                    suma += m.calcularPromedio();
                     contador++;
                    }
                     if (contador > 0) {
                        double promedioGeneral = suma / contador;
                        System.out.println("Promedio general: " + promedioGeneral);
                    } else {
                        System.out.println("No tiene materias asignadas.");
                    }
                        break;
                case 5:
                    if (carrera == null) {
                        System.out.println("Primero cree la carrera.");
                        break;
                    }
                    carrera.listarEstudiantes();
                    break;

                case 6: 
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }

        sc.close();
    }
}

    

