public class Estudiante {
    private String nombre;
    private String Curso;


    public Estudiante(String nombre, String curso) {
        this.nombre = nombre;
        Curso = curso;
    }

    public String getNombre() {
        return nombre;
    }
    public String getCurso() {
        return Curso;
    }
    public void setCurso(String curso) {
        Curso = curso;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getinfoEstudiante(){
        return "No Asignado";
    }

}