package zona_fit.presentacion;

import zona_fit.datos.ClienteDao;
import zona_fit.datos.IClienteDao;
import zona_fit.dominio.Cliente;

import java.util.List;
import java.util.Scanner;

public class ZonaFitAPP {
    public static void main(String[] args) {
        zonaFitAPP();
    }

    private static void zonaFitAPP() {
        boolean salir = false;
        Scanner scan = new Scanner(System.in);
        IClienteDao clienteDao = new ClienteDao();

        while(!salir){
            try{
                dibujarMenu();
                //Pedimos que ingrese una opcion
                System.out.print("Selecione una opción: ");
                int opcion = Integer.parseInt(scan.nextLine());
                //Llamamaos al metodo para que ejectue las acciones de acuerdo a las opciones ingresadas
                salir = ejecutarOpcion(opcion,scan,clienteDao);
            } catch (Exception e) {
                System.out.println("Error al ejecutar la opción: "+e.getMessage());
                e.getStackTrace();
            }
            System.out.println();
        }
    }

    private static boolean ejecutarOpcion(int opcion, Scanner scan, IClienteDao clienteDao) {
        switch (opcion){
            case 1 -> listarClientes(clienteDao);
            case 2 -> buscarClienteporID(scan, clienteDao);
            case 3 -> agregarCliente(scan,clienteDao);
            //case 4 -> modificarCliente(scan,clienteDao);
            //case 5 -> eliminarCliente(scan,clienteDao);
            case 6 -> {
                System.out.println("Hasta Pronto!");
                return true;
            }
            default -> System.out.println("Opcion incorrecta.");
        }

        return false;
    }

    private static void agregarCliente(Scanner scan, IClienteDao clienteDao) {
        System.out.println("*** Alta de Cliente ****");
        // Solicitamos al usuario el nombre del cliente y lo guardamos en la variable nombre
        System.out.print("\t Ingrese el nombre del cliente: ");
        String nombre = scan.nextLine();
        // Solicitamos al usuario el apellido del cliente y lo guardamos en la variable apellido
        System.out.print("\t Ingrese el apellido del cliente: ");
        String apellido = scan.nextLine();
        // Solicitamos al usuario el apellido del cliente y lo guardamos en la variable apellido
        System.out.print("\t Ingrese la membresía del cliente: ");
        int membresia = Integer.parseInt(scan.nextLine());
        Cliente clienteNuevo = new Cliente(nombre,apellido,membresia);
        boolean clienteCreado = clienteDao.agregarCliente(clienteNuevo);
        if (clienteCreado){
            System.out.println("Cliente creado con éxito!");
            System.out.println(clienteNuevo);
        }
    }

    private static void buscarClienteporID(Scanner scan, IClienteDao clienteDao) {
        System.out.print("Ingrese el Id de cliente que desea buscar: ");
        int idClienteAbuscar = Integer.parseInt(scan.nextLine());
        Cliente clienteAbuscar = new Cliente(idClienteAbuscar);
        boolean clienteEncontrado = clienteDao.buscarClientePorID(clienteAbuscar);
        if(clienteEncontrado){
            System.out.println("La busqueda terminó con exito! El cliente encontrado: ");
            System.out.println(clienteAbuscar);
        }else{
            System.out.println("El cliente con ese ID no se encontró en la Base de Datos");
        }
    }

    private static void listarClientes(IClienteDao clienteDao) {
        List<Cliente> clientes = clienteDao.listarClientes();
        clientes.forEach(System.out::println);
    }

    private static void dibujarMenu() {
        System.out.println("""
                *** Zona Fit APP (Gym) ***
                1. Listar Clientes
                2. Buscar Cliente por ID
                3. Agregar Cliente
                4. Modificar Cliente
                5. Eliminar Cliente
                6. Salir
                """);
    }
}
