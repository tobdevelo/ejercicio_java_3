package t5.p1;
 class Producto {
    String nombre;
    double precio;  
    int stock;

    Producto() {
        this.nombre = "Desconocido";
        this.precio = 0.0;
        this.stock = 0;
    }
    Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock + " unidades");
    }
}
