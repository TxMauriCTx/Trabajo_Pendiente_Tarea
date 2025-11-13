package Comida;

public class Pedido extends Restaurante{
     private String NumeroDeMesa;

    public Pedido(String nombreDelPlato, int precioPlato, String numeroDeMesa) {
        super(nombreDelPlato, precioPlato);
        NumeroDeMesa = numeroDeMesa;




    }

    @Override
    public void MostrarInfo() {
        super.MostrarInfo();
        System.out.println("El pedido es de la Mesa : " + NumeroDeMesa);
    }
}


