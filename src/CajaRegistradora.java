public class CajaRegistradora extends Thread {

    // Nombre de la caja registradora
    private String nombreCaja;

    // Comprador que será atendido por esta caja
    private Comprador comprador;

    // Tiempo inicial para medir la simulación
    private long tiempoInicio;

    // Constructor: asigna la caja, el comprador y el tiempo inicial
    public CajaRegistradora(String nombreCaja, Comprador comprador, long tiempoInicio) {
        this.nombreCaja = nombreCaja;
        this.comprador = comprador;
        this.tiempoInicio = tiempoInicio;
    }

    @Override
    public void run() {

        System.out.println("La " + nombreCaja +
                " comienza a atender a " + comprador.getNombre());

        double total = 0;

        // Recorre todos los artículos del comprador
        for (Articulo articulo : comprador.getArticulos()) {

            try {
                // Simula el tiempo de cobro del producto
                Thread.sleep(articulo.getTiempo() * 1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            total += articulo.getCosto();

            System.out.println("Producto: " + articulo.getNombre()
                    + " | Precio: $" + articulo.getCosto()
                    + " | Tiempo: " + articulo.getTiempo() + " seg");

            System.out.println("Tiempo transcurrido: "
                    + (System.currentTimeMillis() - tiempoInicio) / 1000
                    + " segundos");
        }

        System.out.println("La " + nombreCaja +
                " terminó de atender a " + comprador.getNombre());

        System.out.println("TOTAL DE COMPRA: $" + total);
    }
}

// En general esta clase busca primeramente asignar una caja registradora al comprador, para empezar con el proceso de atencion
// En la ejecucion de la misma, se procesa uno por uno los articulos, simulando el tiempo de cobro
// Se calcula el tiempo de atencion y por ultimo se da el valor total de la compra