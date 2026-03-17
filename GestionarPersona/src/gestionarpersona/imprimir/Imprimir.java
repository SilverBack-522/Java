package gestionarpersona.imprimir;

public class Imprimir {
    
    public static void impEncabezado(){
      System.out.println("P. Nombre\t\tS. Nombre\t\tP. Apellido\t\tS. Apellido"+
              "\t\tEdad\t\tProfesion\t\tSueldo\t\tDocumento");
      System.out.println("====================================================================================================================================================");
    }
    
    public static void imprimirFila(gestionarpersona.Persona[] tabla, int fila){
        System.out.println(tabla[fila].toString());
        System.out.println("");
    }
    
    
}
