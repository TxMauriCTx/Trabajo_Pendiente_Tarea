package Comida;

public class RestauranteMain {
    public static void main(String[] args) {
        Restaurante cliente1 = new Pedido("Pollo a la Brasa",25,"Mesa 03");
        Restaurante cliente2 = new Pedido("Arroz Chaufa",20,"Mesa 05");
        Restaurante cliente3 = new Pedido("Lomo Saltado",22,"Mesa 01");
        Restaurante cliente4 = new Pedido("Pollo a la Plancha",30,"Mesa 10");
        Restaurante cliente5 = new Pedido("Aeropuerto Mixto ",25,"Mesa 15");

        cliente1.MostrarInfo();
        System.out.println("============================================================");
        cliente2.MostrarInfo();
        System.out.println("============================================================");
        cliente3.MostrarInfo();
        System.out.println("============================================================");
        cliente4.MostrarInfo();
        System.out.println("============================================================");
        cliente5.MostrarInfo();

        System.out.println("==============================================================");

        Restaurante delivery1 = new Delivery("Lomo Saltado",22,"Carlos Huamán","Jr. Los Sauces 145","12:30 p.m.");
        Restaurante delivery2 = new Delivery("Arroz Chaufa Especial",26,"María Paredes","Av. Miraflores 580","1:00 p.m.");
        Restaurante delivery3 = new Delivery("Tallarines Verdes con Bistec",27,"Luis Rojas","Calle San Pedro 312","1:25 p.m.");
        Restaurante delivery4 = new Delivery("Ceviche Mixto",30,"Andrea López","Av. Central 420","1:50 p.m.");
        Restaurante delivery5 = new Delivery("Pollo a la Brasa con papas y ensalada",24,"Miguel Torres","Jr. Las Palmeras 210","2:15 p.m.");

        delivery1.MostrarInfo();
        System.out.println("==============================================================");
        delivery2.MostrarInfo();
        System.out.println("==============================================================");
        delivery3.MostrarInfo();
        System.out.println("==============================================================");
        delivery4.MostrarInfo();
        System.out.println("==============================================================");
        delivery5.MostrarInfo();

        System.out.println("============================================================================================");
        System.out.println("Mientra me la Cantidad de Comida que hemos echo: " + Restaurante.CantidadDeplatos);

    }



}
