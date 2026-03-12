public class Lector {
    private int id;
    private String nombre;
    private String correo;
    private String codigoLector;

    public Lector() {
        this(0, "", "", "");
    }

    public Lector(int id, String nombre) {
        this(id, nombre, "", "");
    }

    public Lector(int id, String nombre, String correo, String codigoLector) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.codigoLector = codigoLector;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCodigoLector() {
        return codigoLector;
    }

    public void setCodigoLector(String codigoLector) {
        this.codigoLector = codigoLector;
    }

    public String mostrarInformacion() {
        return "Lector{id=" + id + ", nombre='" + nombre + "', correo='" + correo
                + "', codigoLector='" + codigoLector + "'}";
    }

    public String mostrarInformacion(boolean incluirCorreo) {
        if (incluirCorreo) {
            return mostrarInformacion();
        }
        return "Lector{id=" + id + ", nombre='" + nombre + "', codigoLector='" + codigoLector + "'}";
    }

    @Override
    public String toString() {
        return mostrarInformacion();
    }
}