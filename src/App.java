

public class App {
    public static void main(String[] args) {
        // Creamos el modelo
        Pedido miPedido = new Pedido("Marco Santiago", "Decant 10ml - Eros", 25.0);

        // Instanciamos el servicio y procesamos
        PedidoService service = new PedidoService();
        service.registrar(miPedido);
        System.out.println("prueba");
    }
}
