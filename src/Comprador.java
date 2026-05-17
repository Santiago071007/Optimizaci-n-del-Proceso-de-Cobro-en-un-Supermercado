public class Comprador {

//Nombre del comprador en el supermercado
    private String nombre;

// Lista con la clase Articulo de los productos/articulos que lleva el comprador
    private Articulo[] articulos;


// crear el constructor que permite la creacion de un comprador y la lista de productos que lleva, ya que la clase  Comprador almacena objetos de tipo Articulo para representar su compra
    public Comprador(String nombre, Articulo[] articulos) {
        this.nombre = nombre;
        this.articulos = articulos;
    }


// Retorna el nombre del comprador
    public String getNombre() {
        return nombre;
    }


// Retorna la lista de articulos
    public Articulo[] getArticulos() {
        return articulos;
    }
}