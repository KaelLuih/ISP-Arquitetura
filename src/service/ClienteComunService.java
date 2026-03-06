package service;

public class ClienteComunService implements ICadastroCliente{
    @Override
    public void cadastrarCliente(String nome, String email) {
        System.out.println("COMUN: Cadastro " + nome);
    }

    @Override
    public String buscarClientePorEmail(String email) {
        return "COMUN Encontrado cliente com email" + email;
    }
}
