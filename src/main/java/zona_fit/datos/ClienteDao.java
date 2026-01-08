package zona_fit.datos;

import zona_fit.dominio.Cliente;

import java.util.List;

public class ClienteDao implements IClienteDao{
    @Override
    public List<Cliente> listarClientes() {
        return List.of();
    }

    @Override
    public boolean buscarClientePorID(Cliente cliente) {
        return false;
    }

    @Override
    public boolean agregarCliente(Cliente cliente) {
        return false;
    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        return false;
    }

    @Override
    public boolean eliminarCliente(Cliente cliente) {
        return false;
    }
}
