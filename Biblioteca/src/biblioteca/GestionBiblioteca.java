import java.util.Scanner;

public class GestionBiblioteca {
    private Scanner scanner = new Scanner(System.in);

    private Libro libro;
    private Lector lector;
    private Prestamo prestamo;
    private ServicioNotificacion servicio;
    
    private Libro listaLibro[] = new Libro[5];
    private Lector listaLector[] = new Lector[5];
    private Prestamo listaPrestamo[] = new Prestamo[5];
    private ServicioNotificacion listaSN[] = new ServicioNotificacion[5];
    
    private int agregarLibro(Libro libro){
        int pos = -1;
        for (int i = 0; i<listaLibro.length; i++){
            if (listaLibro[1] == null){
                listaLibro[i] = libro;
                pos = i;
            }
        }
        return pos;
    }
    private int consultarLibro(int id){
        int pos = -1;
        for (int i = 0 ; i<listaLibro.length; i++){
        if(listaLibro[i].getId() == id){
            return i;
        }
    }
        return pos;
    }

    public void menu() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    menuLibro();
                    break;
                case 2:
                    menuLector();
                    break;
                case 3:
                    menuPrestamo();
                    break;
                case 4:
                    menuServicio();
                    break;
                case 0:
                    System.out.println("Fin del sistema de biblioteca.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n==== SISTEMA DE PRÉSTAMOS EN BIBLIOTECA ====");
        System.out.println("1. CRUD Libro");
        System.out.println("2. CRUD Lector");
        System.out.println("3. CRUD Préstamo");
        System.out.println("4. CRUD Servicio de Notificación");
        System.out.println("0. Salir");
    }

    private void menuLibro() {
        int opcion;
        do {
            System.out.println("\n---- CRUD LIBRO ----");
            System.out.println("1. Crear libro");
            System.out.println("2. Consultar libro");
            System.out.println("3. Actualizar libro");
            System.out.println("4. Eliminar libro");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    int id = leerEntero("Id del libro: ");
                    String titulo = leerTexto("Título: ");
                    String autor = leerTexto("Autor: ");
                    String isbn = leerTexto("ISBN: ");
                    boolean disponible = leerBooleano("¿Está disponible? (true/false): ");
                    libro = new Libro(id, titulo, autor, isbn, disponible);
                    
                    if(this.agregarLibro(libro) != -1){
                        System.out.println("Libro creado correctamente.");
                    }else{
                        System.out.println("Libro no fue encontrado correctamente");
                    }
                        
                    break;
                    
                case 2:
                    id = leerEntero("Id del libro: ");
                    int pos = this.consultarLibro(id);
                    if(pos != -1){
                        libro = this.listaLibro[pos];
                        mostrarObjeto(libro, "No hay libro registrado");
                    }else{
                        System.out.println("No hay libro registrado");
                    }    
                    mostrarObjeto(libro, "No hay libro registrado.");
                    break;
                case 3:
                    id = leerEntero("Id del libro: ");
                    pos = this.consultarLibro(id);
                    if(pos != -1){
                        libro = this.listaLibro[pos];
                        mostrarObjeto(libro, "No hay libro registrado");
                    }else{
                        libro = null;
                        System.out.println("No hay libro registrado");
                    }    
                    mostrarObjeto(libro, "No hay libro registrado.");
                    if (libro == null) {
                        System.out.println("Primero debe crear el libro.");
                    } else {
                        libro.setId(leerEntero("Nuevo id: "));
                        libro.setTitulo(leerTexto("Nuevo título: "));
                        libro.setAutor(leerTexto("Nuevo autor: "));
                        libro.setIsbn(leerTexto("Nuevo ISBN: "));
                        libro.actualizarDisponibilidad(leerBooleano("¿Disponible? (true/false): "), "Actualización manual");
                        System.out.println("Libro actualizado.");
                    }
                    break;
                case 4:
                    libro = null;
                    if (prestamo != null) {
                        prestamo.setLibro(null);
                    }
                    System.out.println("Libro eliminado.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void menuLector() {
        int opcion;
        do {
            System.out.println("\n---- CRUD LECTOR ----");
            System.out.println("1. Crear lector");
            System.out.println("2. Consultar lector");
            System.out.println("3. Actualizar lector");
            System.out.println("4. Eliminar lector");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    int id = leerEntero("Id del lector: ");
                    String nombre = leerTexto("Nombre: ");
                    String correo = leerTexto("Correo: ");
                    String codigo = leerTexto("Código del lector: ");
                    lector = new Lector(id, nombre, correo, codigo);
                    System.out.println("Lector creado correctamente.");
                    break;
                case 2:
                    mostrarObjeto(lector, "No hay lector registrado.");
                    break;
                case 3:
                    if (lector == null) {
                        System.out.println("Primero debe crear el lector.");
                    } else {
                        lector.setId(leerEntero("Nuevo id: "));
                        lector.setNombre(leerTexto("Nuevo nombre: "));
                        lector.setCorreo(leerTexto("Nuevo correo: "));
                        lector.setCodigoLector(leerTexto("Nuevo código del lector: "));
                        System.out.println("Lector actualizado.");
                    }
                    break;
                case 4:
                    lector = null;
                    if (prestamo != null) {
                        prestamo.setLector(null);
                    }
                    System.out.println("Lector eliminado.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void menuPrestamo() {
        int opcion;
        do {
            System.out.println("\n---- CRUD PRÉSTAMO ----");
            System.out.println("1. Crear préstamo");
            System.out.println("2. Consultar préstamo");
            System.out.println("3. Actualizar préstamo");
            System.out.println("4. Eliminar préstamo");
            System.out.println("5. Registrar préstamo y generar recordatorio");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    if (libro == null || lector == null) {
                        System.out.println("Debe existir un libro y un lector para crear el préstamo.");
                    } else {
                        int id = leerEntero("Id del préstamo: ");
                        String fechaPrestamo = leerTexto("Fecha de préstamo: ");
                        String fechaDevolucion = leerTexto("Fecha de devolución: ");
                        String estado = leerTexto("Estado: ");
                        prestamo = new Prestamo(id, fechaPrestamo, fechaDevolucion, estado, libro, lector);
                        System.out.println("Préstamo creado correctamente.");
                    }
                    break;
                case 2:
                    mostrarObjeto(prestamo, "No hay préstamo registrado.");
                    break;
                case 3:
                    if (prestamo == null) {
                        System.out.println("Primero debe crear el préstamo.");
                    } else {
                        prestamo.setId(leerEntero("Nuevo id: "));
                        prestamo.setFechaPrestamo(leerTexto("Nueva fecha de préstamo: "));
                        prestamo.setFechaDevolucion(leerTexto("Nueva fecha de devolución: "));
                        prestamo.setEstado(leerTexto("Nuevo estado: "));
                        System.out.println("Préstamo actualizado.");
                    }
                    break;
                case 4:
                    prestamo = null;
                    if (libro != null) {
                        libro.setDisponible(true);
                    }
                    System.out.println("Préstamo eliminado.");
                    break;
                case 5:
                    if (prestamo == null) {
                        System.out.println("Primero debe crear el préstamo.");
                    } else {
                        prestamo.registrarPrestamo(servicio);
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void menuServicio() {
        int opcion;
        do {
            System.out.println("\n---- CRUD SERVICIO DE NOTIFICACIÓN ----");
            System.out.println("1. Crear servicio");
            System.out.println("2. Consultar servicio");
            System.out.println("3. Actualizar servicio");
            System.out.println("4. Eliminar servicio");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    int id = leerEntero("Id del servicio: ");
                    String nombre = leerTexto("Nombre del servicio: ");
                    String medio = leerTexto("Medio de notificación: ");
                    boolean activo = leerBooleano("¿Activo? (true/false): ");
                    servicio = new ServicioNotificacion(id, nombre, medio, activo);
                    System.out.println("Servicio creado correctamente.");
                    break;
                case 2:
                    mostrarObjeto(servicio, "No hay servicio registrado.");
                    break;
                case 3:
                    if (servicio == null) {
                        System.out.println("Primero debe crear el servicio.");
                    } else {
                        servicio.setId(leerEntero("Nuevo id: "));
                        servicio.setNombreServicio(leerTexto("Nuevo nombre del servicio: "));
                        servicio.setMedio(leerTexto("Nuevo medio: "));
                        servicio.setActivo(leerBooleano("¿Activo? (true/false): "));
                        System.out.println("Servicio actualizado.");
                    }
                    break;
                case 4:
                    servicio = null;
                    System.out.println("Servicio eliminado.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void mostrarObjeto(Object objeto, String mensajeSiNoExiste) {
        if (objeto == null) {
            System.out.println(mensajeSiNoExiste);
        } else {
            System.out.println(objeto);
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero válido.");
            }
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    private boolean leerBooleano(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = scanner.nextLine().trim().toLowerCase();
            if (valor.equals("true") || valor.equals("false")) {
                return Boolean.parseBoolean(valor);
            }
            System.out.println("Ingrese true o false.");
        }
    }
}