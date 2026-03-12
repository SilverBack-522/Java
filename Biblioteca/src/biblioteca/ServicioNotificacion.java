public class ServicioNotificacion {
    private int id;
    private String nombreServicio;
    private String medio;
    private boolean activo;

    public ServicioNotificacion() {
        this(0, "", "", false);
    }

    public ServicioNotificacion(int id, String nombreServicio) {
        this(id, nombreServicio, "", false);
    }

    public ServicioNotificacion(int id, String nombreServicio, String medio, boolean activo) {
        this.id = id;
        this.nombreServicio = nombreServicio;
        this.medio = medio;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public String getMedio() {
        return medio;
    }

    public void setMedio(String medio) {
        this.medio = medio;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String generarRecordatorio(Prestamo prestamo) {
        if (!activo) {
            return "El servicio de notificación está inactivo.";
        }
        return "Recordatorio generado para el lector " + prestamo.getLector().getNombre()
                + " por el libro '" + prestamo.getLibro().getTitulo()
                + "'. Fecha estimada de devolución: " + prestamo.getFechaDevolucion();
    }

    public String generarRecordatorio(Prestamo prestamo, String mensajePersonalizado) {
        if (!activo) {
            return "El servicio de notificación está inactivo.";
        }
        return mensajePersonalizado + " | Libro: " + prestamo.getLibro().getTitulo()
                + " | Lector: " + prestamo.getLector().getNombre();
    }

    public String mostrarInformacion() {
        return "ServicioNotificacion{id=" + id + ", nombreServicio='" + nombreServicio
                + "', medio='" + medio + "', activo=" + (activo ? "SI" : "NO") + "}";
    }

    @Override
    public String toString() {
        return mostrarInformacion();
    }
}