public class Alumno {
    private int legajo;
    private String nombre;
    private String[] materias;
    private int[] notas;


    public Alumno(int legajo, String nombre, int cantidadMaterias) {
        this.legajo = legajo;
        this.nombre = nombre;
        // La cantidad de materias se define en el constructor.
        this.materias = new String[cantidadMaterias];
        this.notas = new int[cantidadMaterias];
    }


    public void cargarMateriaYNota(int indice, String materia, int nota) {
        if (indice >= 0 && indice < materias.length) {
            this.materias[indice] = materia;
            this.notas[indice] = nota;
        } else {
            System.out.println("Error: Índice fuera de rango para cargar materia y nota.");
        }
    }

    /*
     * Calcula el promedio total de las notas del alumno (Requisito 3).
     */
    
    public double calcularPromedio() {
        if (notas.length == 0) {
            return 0.0;
        }
        int sumaNotas = 0;
        for (int nota : notas) {
            sumaNotas += nota;
        }
        return (double) sumaNotas / notas.length;
    }

    // Getters para acceder a los atributos
    public int getLegajo() { return legajo; }
    public String getNombre() { return nombre; }
    public String[] getMaterias() { return materias; }
    public int[] getNotas() { return notas; }
}