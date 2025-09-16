package t5.test;
import t5.vehiculo.Vehiculo;
import t5.vehiculo.moto.Moto;
public class Test {
    public static void main(String[] args) {
        Vehiculo v1 = new Vehiculo("coche");
        Moto m1 = new Moto("moto");

        System.out.println("Tipo de vehiculo: " + v1.tipo);
       


        System.out.println("Tipo de vehiculo: " + v1.getTipo());
        System.out.println("Tipo de moto: " + m1.getTipo());
    }
}
