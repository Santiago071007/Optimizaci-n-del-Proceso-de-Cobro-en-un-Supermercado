public class Articulo {

    private String nombre;
    private double costo;
    private int tiempo;

    public Articulo(String nombre, double costo, int tiempo) {
        this.nombre = nombre; 
        this.costo = costo;
        this.tiempo = tiempo;
    }

    // El atributo "nombre" hace referencia al nombre del articulo o producto

    public String getNombre() {
        return nombre;
    }

    // El atributo "costo" hace referencia al costo de dicho articulo o producto

    public double getCosto() {
        return costo;
    }

    // El atributo "costo" hace referencia al tiempo que se demora la cajera en procesar el pago del articulo

    public int getTiempo() {
        return tiempo;
    }
}