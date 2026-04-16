package services;

import models.Cliente;
import models.Pedido;
import models.Producto;

import java.util.ArrayList;

public class CafeteriaService {
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Producto> listaProductos;
    private ArrayList<Pedido> listaPedidos;

    private int contadorClientes;
    private int contadorProductos;
    private int contadorPedidos;

    public CafeteriaService() {
        listaClientes = new ArrayList<>();
        listaProductos = new ArrayList<>();
        listaPedidos = new ArrayList<>();

        contadorClientes = 1;
        contadorProductos = 1;
        contadorPedidos = 1;
    }

    public Cliente buscarClientePorNombre(String nombre) {
        for (Cliente cliente : listaClientes) {
            if (cliente.getNombre().equalsIgnoreCase(nombre)) {
                return cliente;
            }
        }
        return null;
    }

    public Pedido buscarPedidoPorId(int idPedido) {
        for (Pedido pedido : listaPedidos) {
            if (pedido.getId() == idPedido) {
                return pedido;
            }
        }
        return null;
    }

    public Pedido crearPedido(String nombreCliente, String nombreProducto, double precioProducto) {
        Cliente cliente = buscarClientePorNombre(nombreCliente);

        if (cliente == null) {
            cliente = new Cliente(contadorClientes++, nombreCliente);
            listaClientes.add(cliente);
        }

        Producto producto = new Producto(contadorProductos++, nombreProducto, precioProducto);
        listaProductos.add(producto);

        Pedido pedido = new Pedido(contadorPedidos++, cliente);
        pedido.agregarProducto(producto);
        listaPedidos.add(pedido);

        return pedido;
    }

    public boolean agregarProductoAPedido(String nombreCliente, int idPedido, String nombreProducto, double precioProducto) {
        Pedido pedido = buscarPedidoPorId(idPedido);

        if (pedido == null) {
            return false;
        }

        if (!pedido.getCliente().getNombre().equalsIgnoreCase(nombreCliente)) {
            return false;
        }

        Producto producto = new Producto(contadorProductos++, nombreProducto, precioProducto);
        listaProductos.add(producto);
        pedido.agregarProducto(producto);

        return true;
    }

    public String mostrarClientes() {
        if (listaClientes.isEmpty()) {
            return "No hay clientes registrados.";
        }

        String texto = "=== CLIENTES ===\n\n";
        for (Cliente cliente : listaClientes) {
            texto += cliente.mostrarDatos() + "\n\n";
        }
        return texto;
    }

    public String mostrarProductos() {
        if (listaProductos.isEmpty()) {
            return "No hay productos registrados.";
        }

        String texto = "=== PRODUCTOS ===\n\n";
        for (Producto producto : listaProductos) {
            texto += producto.mostrarProducto() + "\n\n";
        }
        return texto;
    }

    public String mostrarPedidos() {
        if (listaPedidos.isEmpty()) {
            return "No hay pedidos registrados.";
        }

        String texto = "=== PEDIDOS ===\n\n";
        for (Pedido pedido : listaPedidos) {
            texto += pedido.mostrarPedido() + "\n\n";
        }
        return texto;
    }
}