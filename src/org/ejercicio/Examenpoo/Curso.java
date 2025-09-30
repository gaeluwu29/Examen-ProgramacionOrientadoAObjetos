public class Curso {
    private String nombreCurso;
    private int creditos;
    
    public Curso(String nombreCurso, int creditos) {
        this.nombreCurso = nombreCurso;
        this.creditos = creditos;
    }
    public String getNombreCurso() {
        return nombreCurso;
    }
    public int getCreditos() {
        return creditos;
    }
    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }
    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public String ImprimirTodo(){
        return "Curso: " + this.nombreCurso + ", Creditos: " + this.creditos;
    }

    public String estudiantesFMAT() {
        Curso curso1 = new Curso("Matematicas", 4);
        Estudiante estudiante1 = new Estudiante("Pedro", curso1.getNombreCurso());
        Curso curso2 = new Curso("Fisica", 4);
        Estudiante estudiante2 = new Estudiante("Maria", curso.getNombreCurso());
        estudiante1.setCurso(curso.getNombreCurso());
        Estudiante estudiante3 = new Estudiante("Luis", curso.getNombreCurso());
        Curso curso3 = new Curso("NO asignasdo", 0);
        Estudiante estudiante4 = new Estudiante("Ana", curso3.getNombreCurso());
    }
}