package zona_fit.datos;

import com.mysql.cj.PreparedQuery;
import zona_fit.conexion.Conexion;
import zona_fit.dominio.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClienteDao implements IClienteDao{
    @Override
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection con = Conexion.getConnection();
        String sql = "SELECT * FROM cliente ORDER BY id";

        try{
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while(rs.next()){
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));
                clientes.add(cliente);
            }
        } catch (Exception e) {
            System.out.println("Error al listar los clientes: "+e.getMessage());
        }finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar conexion");
            }
        }

        return clientes;
    }

    @Override
    public boolean buscarClientePorID(Cliente cliente) {
        PreparedStatement ps; // Este objeto me sirve para armar y ejecutar los querys en my sql
        ResultSet rs;  //Es una lista, en donde se van a almacenar los datos encontrados
        Connection con = Conexion.getConnection();
        String sql = "SELECT * FROM cliente WHERE id = ?";
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            rs = ps.executeQuery();
            if (rs.next()){
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));
                return true;
            }
        } catch (Exception e) {
            System.out.println("Error al recuperar el cliente por ID: "+e.getMessage());;
        }finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar conexión");
            }
        }
        return false;
    }

    @Override
    public boolean agregarCliente(Cliente cliente) {
        PreparedStatement ps ;
        Connection con= Conexion.getConnection();
        String sql = "INSERT INTO cliente (nombre,apellido,membresia) VALUES (?,?,?)";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1,cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setInt(3,cliente.getMembresia());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al crear el Cliente: "+e.getMessage());
        }finally {
            try{
                con.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión");
            }
        }
        return false;
    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = Conexion.getConnection();
        String sql = "UPDATE cliente SET nombre = ?, apellido=?, membresia =? WHERE id=?";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1,cliente.getNombre());
            ps.setString(2,cliente.getApellido());
            ps.setInt(3,cliente.getMembresia());
            ps.setInt(4,cliente.getId());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al modificar el cliente: "+e.getMessage());
        }finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión");
            }
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(Cliente cliente) {
        PreparedStatement ps ;
        Connection con = Conexion.getConnection();
        String sql = "DELETE FROM cliente WHERE id = ?";
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1,cliente.getId());
            int colAfectadas= ps.executeUpdate();
            if(colAfectadas>0){
                return true;
            }
        } catch (Exception e) {
            System.out.println("Error al eliminar el cliente");
        }finally {
            try{
                con.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexion");
            }
        }
        return false;
    }
}
