import java.util.Scanner;

public class SistemaNotasMain {

    // --- Requisito 1: Carga de datos parametrizada en main ---
    private static Examen inicializarSistema() {
        int CANTIDAD_ALUMNOS = 3; 
        int NOTA_MINIMA_APROBACION = 6; 
        Examen sistemaExamen = new Examen(CANTIDAD_ALUMNOS, NOTA_MINIMA_APROBACION);

        Alumno alumno1 = new Alumno(101, "Ignacio Videla", 3);
        alumno1.cargarMateriaYNota(0, "Matemáticas", 7);
        alumno1.cargarMateriaYNota(1, "Programación 2", 5);
        alumno1.cargarMateriaYNota(2, "Base de Datos", 9);
        sistemaExamen.cargarAlumno(0, alumno1);

        Alumno alumno2 = new Alumno(202, "Bruno Diaz", 4);
        alumno2.cargarMateriaYNota(0, "Sistemas Operativos", 6);
        alumno2.cargarMateriaYNota(1, "Química", 4);
        alumno2.cargarMateriaYNota(2, "Inglés Técnico", 8);
        alumno2.cargarMateriaYNota(3, "Gestión Empresarial", 10);
        sistemaExamen.cargarAlumno(1, alumno2);
        
        Alumno alumno3 = new Alumno(303, "Carla Perez", 2);
        alumno3.cargarMateriaYNota(0, "Cálculo", 3);
        alumno3.cargarMateriaYNota(1, "Comunicación", 5); 
        sistemaExamen.cargarAlumno(2, alumno3);


        System.out.println(" Sistema de gestión de notas inicializado con " + CANTIDAD_ALUMNOS + " alumnos.");
        System.out.println("   Nota de Aprobación Requerida: " + NOTA_MINIMA_APROBACION + ".");
        return sistemaExamen;
    }

    // --- Requisito 5: Implementar un menú de opciones ---
    public static void main(String[] args) {
        Examen sistema = inicializarSistema();
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;
        
        do {
            System.out.println("\n==============================================");
            System.out.println("          📊 MENÚ DE GESTIÓN ACADÉMICA        ");
            System.out.println("==============================================");
            System.out.println("1. Listado de Notas y Estado (APROBADO/REPROBADO)"); // Requisito 2
            System.out.println("2. Calcular y Mostrar Promedios Totales");          // Requisito 3
            System.out.println("3. Materias con Nota Superior al Promedio Individual");// Requisito 4
            System.out.println("0. Salir del Sistema");
            System.out.println("----------------------------------------------");
            System.out.print("Ingrese una opción: ");

            // Se usa Scanner solo para el menú, no para la carga de datos inicial.
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                
                switch (opcion) {
                    case 1:
                        sistema.mostrarListadoNotasYEstado();
                        break;
                    case 2:
                        sistema.calcularYMostrarPromediosTotales();
                        break;
                    case 3:
                        sistema.materiasConNotaSuperiorAlPromedio();
                        break;
                    case 0:
                        System.out.println("Gracias por usar el sistema. ¡Adiós!");
                        break;
                    default:
                        System.out.println("Opción no válida. Por favor, seleccione una opción del menú.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, ingrese un número.");
                scanner.next(); // Consumir la entrada inválida
                opcion = -1; 
            }

        } while (opcion != 0);

        scanner.close();
    }
}