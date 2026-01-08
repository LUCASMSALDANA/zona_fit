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
            case 4 -> modificarCliente(scan,clienteDao);
            case 5 -> eliminarCliente(scan,clienteDao);
            case 6 -> {
                System.out.println("Hasta Pronto!");
                return true;
            }
            default -> System.out.println("Opcion incorrecta.");
        }

        return false;
    }

    private static void eliminarCliente(Scanner scan, IClienteDao clienteDao) {
        System.out.println("*** Baja de Cliente ****");
        // Solicitamos al usuario el Id del cliente y lo guardamos en la variable idCliente
        System.out.print("\t Ingrese el ID del cliente a modificar: ");
        int idCliente = Integer.parseInt(scan.nextLine());
        Cliente cliente = new Cliente(idCliente);
        boolean clienteEliminado = clienteDao.eliminarCliente(cliente);
        if (clienteEliminado){
            System.out.println("El cliente con el id: "+idCliente +" ha sido eliminado");
        } else {
            System.out.println("No se encontró un cliente asociado a ese ID");
        }
    }

    private static void modificarCliente(Scanner scan, IClienteDao clienteDao) {
        System.out.println("*** Modificación de Cliente ****");
        // Solicitamos al usuario el Id del cliente y lo guardamos en la variable idCliente
        System.out.print("\t Ingrese el ID del cliente a modificar: ");
        int idCliente = Integer.parseInt(scan.nextLine());

        //Primero vamos a verificar que el cliente exista
        Cliente clienteEnDB = new Cliente(idCliente);
        boolean clienteExiste = clienteDao.buscarClientePorID(clienteEnDB);
        if(clienteExiste){
            System.out.println(clienteEnDB);

            // Solicitamos al usuario el nombre del cliente y lo guardamos en la variable nombre
            System.out.print("\t Ingrese el nuevo nombre del cliente: ");
            String input = scan.nextLine();
            String nombre = input.isBlank()? clienteEnDB.getNombre() : input ;

            // Solicitamos al usuario el apellido del cliente y lo guardamos en la variable apellido
            System.out.print("\t Ingrese el nuevo apellido del cliente: ");
            input = scan.nextLine();
            String apellido = input.isBlank()? clienteEnDB.getApellido() : input ;
            // Solicitamos al usuario la membresia del cliente y lo guardamos en la variable membresia
            System.out.print("\t Ingrese la membresía del cliente: ");
            input = scan.nextLine();
            int membresia = input.isBlank()? clienteEnDB.getMembresia() : Integer.parseInt(input);

            Cliente clienteAgrabar= new Cliente(idCliente,nombre,apellido,membresia);
            if(!clienteAgrabar.equals(clienteEnDB)){
                boolean clienteModificado = clienteDao.modificarCliente(clienteAgrabar);
                if (clienteModificado){
                    System.out.println("Cliente modificado con éxito!");
                    System.out.println(clienteAgrabar);
                }
            }else {
                System.out.println("No se realizaron cambios en el cliente");
            }

        }else {
            System.out.println("No existe un cliente asociado a ese ID");
        }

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
