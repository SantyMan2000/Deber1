
public class PedidoService {

    // En la fase 1 no usábamos @Inject, lo hacíamos manual
    private NotificadorMail notificador = new NotificadorMail();

    public void registrar(Pedido pedido) {
        System.out.println("Registrando pedido para: " + pedido.getCliente());
        System.out.println("Producto: " + pedido.getProducto());
        
        // Lógica de negocio simple
        notificador.enviar("¡Pedido de " + pedido.getProducto() + " procesado!");
    }
}
