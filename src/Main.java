import service.ClienteComunService;
import service.ClienteVIPService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        ClienteComunService comum = new ClienteComunService();
        comum.cadastrarCliente("Joao", "Joao@email.com");
        System.out.println(comum.buscarClientePorEmail("Joao@email.com"));

        ClienteVIPService vip = new ClienteVIPService();
        vip.cadastrarCliente("Pedrp", "Pedro@email.com");
        vip.enviarNotificacao("pedrp@email.com", "Promoção exclusiva!");
        vip.aplicarDescontoVIP("pedro@email.com", 15);
    }
}