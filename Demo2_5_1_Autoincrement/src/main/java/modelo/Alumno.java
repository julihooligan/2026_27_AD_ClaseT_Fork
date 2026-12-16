package modelo;

public class Alumno {
    private int id;
    private String nombre;
    private String email;
    private String ciclo;

    public Alumno(String nombre, String email, String ciclo) {
//        this.nombre = nombre;
//        this.email = email;
//        this.ciclo = ciclo;
        this(0, nombre, email, ciclo);
    }

    public Alumno(int id, String nombre, String email, String ciclo) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.ciclo = ciclo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getCiclo() {
        return ciclo;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", ciclo='" + ciclo + '\'' +
                '}';
    }
}
