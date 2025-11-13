package Comida;

public class Delivery extends Restaurante{
   private String NombreRepartidor;
   private String Direccion;
   private String HoraDeEntrega;

    public Delivery(String nombreDelPlato, int precioPlato, String nombreRepartidor, String direccion, String horaDeEntrega) {
        super(nombreDelPlato, precioPlato);
        NombreRepartidor = nombreRepartidor;
        Direccion = direccion;
        HoraDeEntrega = horaDeEntrega;
    }

    @Override
    public void MostrarInfo() {
        super.MostrarInfo();
        System.out.println("El pedido que lo esta llevando el Señor es el Nombre de: " + NombreRepartidor);
        System.out.println("El pedido que Direccion esta para la Entrega : " + Direccion);
        System.out.println("El el pedido a que hota llego  : " + HoraDeEntrega);
    }
}
