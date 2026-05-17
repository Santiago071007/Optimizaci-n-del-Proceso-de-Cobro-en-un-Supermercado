public class Main {

    public static void main(String[] args) {

        // Artículos del sistema
        Articulo a1 = new Articulo("Arroz", 5000, 2);
        Articulo a2 = new Articulo("Leche", 3500, 1);
        Articulo a3 = new Articulo("Pan", 2000, 3);
        Articulo a4 = new Articulo("Cereal", 8000, 2);
        Articulo a5 = new Articulo("Huevos", 18000, 2);
        Articulo a6 = new Articulo("Queso", 9500, 1);
        Articulo a7 = new Articulo("Jugo", 7000, 2);
        Articulo a8 = new Articulo("Galletas", 4000, 1);
        Articulo a9 = new Articulo("Chocolate", 3000, 1);
        Articulo a10 = new Articulo("Aceite", 14000, 3);
        Articulo a11 = new Articulo("Azucar", 4500, 2);
        Articulo a12 = new Articulo("Sal", 2500, 1);
        Articulo a13 = new Articulo("Cafe", 16000, 2);
        Articulo a14 = new Articulo("Atun", 6000, 1);
        Articulo a15 = new Articulo("Pasta", 4200, 2);
        Articulo a16 = new Articulo("Harina", 3800, 1);
        Articulo a17 = new Articulo("Yogurt", 5200, 1);
        Articulo a18 = new Articulo("Mantequilla", 8900, 2);
        Articulo a19 = new Articulo("Pollo", 25000, 4);
        Articulo a20 = new Articulo("Carne", 32000, 5);
        Articulo a21 = new Articulo("Manzanas", 7800, 2);
        Articulo a22 = new Articulo("Bananos", 4500, 1);
        Articulo a23 = new Articulo("Uvas", 11000, 2);
        Articulo a24 = new Articulo("Papas", 6000, 2);
        Articulo a25 = new Articulo("Tomates", 5500, 1);
        Articulo a26 = new Articulo("Cebolla", 3000, 1);
        Articulo a27 = new Articulo("Zanahoria", 3500, 1);
        Articulo a28 = new Articulo("Frijoles", 9000, 3);
        Articulo a29 = new Articulo("Lentejas", 7500, 2);
        Articulo a30 = new Articulo("Detergente", 18000, 3);
        Articulo a31 = new Articulo("Jabon", 4000, 1);
        Articulo a32 = new Articulo("Shampoo", 15000, 2);
        Articulo a33 = new Articulo("Papel Higienico", 22000, 3);
        Articulo a34 = new Articulo("Crema Dental", 6500, 1);
        Articulo a35 = new Articulo("Cepillo Dental", 5000, 1);
        Articulo a36 = new Articulo("Agua", 2500, 1);
        Articulo a37 = new Articulo("Gaseosa", 5500, 2);
        Articulo a38 = new Articulo("Helado", 12000, 2);
        Articulo a39 = new Articulo("Pizza Congelada", 20000, 4);
        Articulo a40 = new Articulo("Hamburguesas", 17000, 3);

        // Compras de los clientes
        Articulo[] compra1 = { a1, a2, a5 };
        Articulo[] compra2 = { a3, a4, a6 };
        Articulo[] compra3 = { a7, a8, a9 };
        Articulo[] compra4 = { a10, a11, a12 };
        Articulo[] compra5 = { a13, a14, a15 };
        Articulo[] compra6 = { a16, a17, a18 };
        Articulo[] compra7 = { a19, a20 };
        Articulo[] compra8 = { a21, a22, a23 };
        Articulo[] compra9 = { a24, a25, a26 };
        Articulo[] compra10 = { a27, a28, a29 };
        Articulo[] compra11 = { a30, a31 };
        Articulo[] compra12 = { a32, a33 };
        Articulo[] compra13 = { a34, a35, a36 };
        Articulo[] compra14 = { a37, a38 };
        Articulo[] compra15 = { a39, a40 };

        // Clientes
        Comprador cliente1 = new Comprador("Carlos", compra1);
        Comprador cliente2 = new Comprador("Laura", compra2);
        Comprador cliente3 = new Comprador("Santiago", compra3);
        Comprador cliente4 = new Comprador("Valentina", compra4);
        Comprador cliente5 = new Comprador("Andres", compra5);
        Comprador cliente6 = new Comprador("Camila", compra6);
        Comprador cliente7 = new Comprador("Juan", compra7);
        Comprador cliente8 = new Comprador("Daniela", compra8);
        Comprador cliente9 = new Comprador("Mateo", compra9);
        Comprador cliente10 = new Comprador("Sara", compra10);
        Comprador cliente11 = new Comprador("Felipe", compra11);
        Comprador cliente12 = new Comprador("Mariana", compra12);
        Comprador cliente13 = new Comprador("Sebastian", compra13);
        Comprador cliente14 = new Comprador("Paula", compra14);
        Comprador cliente15 = new Comprador("David", compra15);

        // Tiempo inicial de simulación
        long tiempoInicio = System.currentTimeMillis();

        // Cajas registradoras (hilos)
        CajaRegistradora caja1 = new CajaRegistradora("Caja 1", cliente1, tiempoInicio);
        CajaRegistradora caja2 = new CajaRegistradora("Caja 2", cliente2, tiempoInicio);
        CajaRegistradora caja3 = new CajaRegistradora("Caja 3", cliente3, tiempoInicio);
        CajaRegistradora caja4 = new CajaRegistradora("Caja 4", cliente4, tiempoInicio);
        CajaRegistradora caja5 = new CajaRegistradora("Caja 5", cliente5, tiempoInicio);
        CajaRegistradora caja6 = new CajaRegistradora("Caja 6", cliente6, tiempoInicio);
        CajaRegistradora caja7 = new CajaRegistradora("Caja 7", cliente7, tiempoInicio);
        CajaRegistradora caja8 = new CajaRegistradora("Caja 8", cliente8, tiempoInicio);
        CajaRegistradora caja9 = new CajaRegistradora("Caja 9", cliente9, tiempoInicio);
        CajaRegistradora caja10 = new CajaRegistradora("Caja 10", cliente10, tiempoInicio);
        CajaRegistradora caja11 = new CajaRegistradora("Caja 11", cliente11, tiempoInicio);
        CajaRegistradora caja12 = new CajaRegistradora("Caja 12", cliente12, tiempoInicio);
        CajaRegistradora caja13 = new CajaRegistradora("Caja 13", cliente13, tiempoInicio);
        CajaRegistradora caja14 = new CajaRegistradora("Caja 14", cliente14, tiempoInicio);
        CajaRegistradora caja15 = new CajaRegistradora("Caja 15", cliente15, tiempoInicio);

        // Iniciar simulación
        caja1.start();
        caja2.start();
        caja3.start();
        caja4.start();
        caja5.start();
        caja6.start();
        caja7.start();
        caja8.start();
        caja9.start();
        caja10.start();
        caja11.start();
        caja12.start();
        caja13.start();
        caja14.start();
        caja15.start();
    }
}