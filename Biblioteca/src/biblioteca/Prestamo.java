public class Prestamo {
    private int id;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private String estado;
    private Libro libro;
    private Lector lector;

    public Prestamo() {
        this(0, "", "", "PENDIENTE", null, null);
    }

    public Prestamo(int id, Libro libro, Lector lector) {
        this(id, "", "", "PENDIENTE", libro, lector);
    }

    public Prestamo(int id, String fechaPrestamo, String fechaDevolucion, String estado, Libro libro, Lector lector) {
        this.id = id;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.estado = estado;
        this.libro = libro;
        this.lector = lector;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(String fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Lector getLector() {
        return lector;
    }

    public void setLector(Lector lector) {
        this.lector = lector;
    }

    public void registrarPrestamo() {
        if (libro != null) {
            libro.setDisponible(false);
        }
        this.estado = "ACTIVO";
    }

    public void registrarPrestamo(ServicioNotificacion servicio) {
        registrarPrestamo();
        if (servicio != null) {
            System.out.println(servicio.generarRecordatorio(this));
        }
    }

    public String mostrarInformacion() {
        String tituloLibro = libro != null ? libro.getTitulo() : "SIN LIBRO";
        String nombreLector = lector != null ? lector.getNombre() : "SIN LECTOR";
        return "Prestamo{id=" + id + ", fechaPrestamo='" + fechaPrestamo
                + "', fechaDevolucion='" + fechaDevolucion + "', estado='" + estado
                + "', libro='" + tituloLibro + "', lector='" + nombreLector + "'}";
    }

    @Override
    public String toString() {
        return mostrarInformacion();
    }
}