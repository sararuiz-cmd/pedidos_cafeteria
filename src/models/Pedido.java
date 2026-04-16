package models;

import java.util.ArrayList;

public class Pedido {
    private int id;
    private Cliente cliente;
    private ArrayList<Producto> listaProductos;

    public Pedido() {
        listaProductos = new ArrayList<>();
    }

    public Pedido(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.listaProductos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(ArrayList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public void agregarProducto(Producto producto) {
        listaProductos.add(producto);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto producto : listaProductos) {
            total += producto.getPrecio();
        }
        return total;
    }

    public String mostrarPedido() {
        String texto = "Pedido ID: " + id + "\n";
        texto += "Cliente: " + cliente.getNombre() + "\n";
        texto += "Productos:\n";

        if (listaProductos.isEmpty()) {
            texto += "Sin productos\n";
        } else {
            for (Producto producto : listaProductos) {
                texto += "- " + producto.getNombre() + " | C$" + producto.getPrecio() + "\n";
            }
        }

        texto += "Total: C$" + calcularTotal();
        return texto;
    }
}