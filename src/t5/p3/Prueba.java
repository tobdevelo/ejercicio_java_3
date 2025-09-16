package t5.p3;

public class Prueba {
    public static void main(String[] args) {
        Persona p1 = new Persona();
        


        p1.edad = "25"; // funciona porque edad tiene acceso de paquete
       // p1.nombre = "Juan"; // Error: nombre has private access in Persona
        p1.setNombre("Juan"); // Usando el setter para asignar el nombre    
        System.out.println("Nombre: " + p1.getNombre());
        System.out.println("Edad: " + p1.edad );//acceso directo porque edad tiene acceso de paquete
    }
}
