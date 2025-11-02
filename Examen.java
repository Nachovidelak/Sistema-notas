public class Examen {
    private Alumno[] alumnos;
    private int notaAprobacion;

    public Examen(int cantidadAlumnos, int notaAprobacion) {
        this.alumnos = new Alumno[cantidadAlumnos];
        this.notaAprobacion = notaAprobacion;
    }

    
    public void cargarAlumno(int indice, Alumno alumno) {
        if (indice >= 0 && indice < alumnos.length) {
            this.alumnos[indice] = alumno;
        } else {
            System.out.println("Error: Índice fuera de rango para cargar alumno.");
        }
    }
    
    
    public void mostrarListadoNotasYEstado() {
        System.out.println("\n--- 2. Listado de Notas y Estado (Aprobado/Reprobado) ---");
        System.out.println(" Nota Mínima de Aprobación: " + notaAprobacion);
        
        for (Alumno alumno : alumnos) {
            if (alumno != null) {
                System.out.println("\n Alumno: " + alumno.getNombre() + " (Legajo: " + alumno.getLegajo() + ")");
                String[] materias = alumno.getMaterias();
                int[] notas = alumno.getNotas();

                for (int i = 0; i < materias.length; i++) {
                    String estado = (notas[i] >= notaAprobacion) ? "APROBADA" : "REPROBADA";
                    System.out.printf("  - %-20s: Nota %2d | Estado: %s\n", materias[i], notas[i], estado);
                }
            }
        }
    }

    // --- Requisito 3: Calcular y mostrar promedios totales ---
    public void calcularYMostrarPromediosTotales() {
        System.out.println("\n--- 3. Promedios Totales Obtenidos por cada Alumno ---");
        for (Alumno alumno : alumnos) {
            if (alumno != null) {
                double promedio = alumno.calcularPromedio();
                System.out.printf(" %s (Legajo %d): Promedio Total: %.2f\n", alumno.getNombre(), alumno.getLegajo(), promedio);
            }
        }
    }

    public void materiasConNotaSuperiorAlPromedio() {
        System.out.println("\n--- 4. Materias con Nota Superior al Promedio General del Alumno ---");
        for (Alumno alumno : alumnos) {
            if (alumno != null) {
                double promedio = alumno.calcularPromedio();
                System.out.printf("\n %s (Promedio General: %.2f)\n", alumno.getNombre(), promedio);
                
                String[] materias = alumno.getMaterias();
                int[] notas = alumno.getNotas();
                boolean tieneMateriasSuperiores = false;

                for (int i = 0; i < materias.length; i++) {
                    if (notas[i] > promedio) {
                        System.out.printf("  - %-20s: Nota %d\n", materias[i], notas[i]);
                        tieneMateriasSuperiores = true;
                    }
                }
                
                if (!tieneMateriasSuperiores) {
                    System.out.println("  * Ninguna materia tiene una nota superior a su promedio general.");
                }
            }
        }
    }
}