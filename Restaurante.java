package Comida;

public class Restaurante {
   private String NombreDelPlato;
   private int PrecioPlato;

    public Restaurante(String nombreDelPlato, int precioPlato) {
        NombreDelPlato = nombreDelPlato;
        PrecioPlato = precioPlato;
        CantidadDeplatos ++;
    }

    public static int CantidadDeplatos = 0;


    public static int ObtenerLaCantidadDePlatos(){
        return CantidadDeplatos;
    }


    public void MostrarInfo(){
        System.out.println("Cual es el plato que va pedir mi estimado: " + NombreDelPlato);
        System.out.println("El Precio del plato que ah Pedido es : " + PrecioPlato);
    }

    public String getNombreDelPlato() {
        return NombreDelPlato;
    }

    public void setNombreDelPlato(String nombreDelPlato) {
        NombreDelPlato = nombreDelPlato;
    }

    public int getPrecioPlato() {
        return PrecioPlato;
    }

    public void setPrecioPlato(int precioPlato) {
        PrecioPlato = precioPlato;
    }

    @Override
    public String toString() {
        return "Restaurante{" +
                "NombreDelPlato='" + NombreDelPlato + '\'' +
                ", PrecioPlato=" + PrecioPlato +
                '}';
    }



}
