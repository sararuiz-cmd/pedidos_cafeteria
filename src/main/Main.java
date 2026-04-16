package main;

import models.Pedido;
import services.CafeteriaService;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        CafeteriaService cafeteria = new CafeteriaService();
        int opcion = 0;

        do {
            try {
                String entrada = JOptionPane.showInputDialog(
                        null,
                        "=== SISTEMA DE PEDIDOS - CAFETERÍA ===\n" +
                                "1. Crear pedido\n" +
                                "2. Agregar producto a pedido\n" +
                                "3. Mostrar clientes\n" +
                                "4. Mostrar productos\n" +
                                "5. Mostrar pedidos\n" +
                                "6. Salir"
                );

                if (entrada == null) {
                    break;
                }

                opcion = Integer.parseInt(entrada);

                switch (opcion) {
                    case 1:
                        crearPedido(cafeteria);
                        break;

                    case 2:
                        agregarProductoAPedido(cafeteria);
                        break;

                    case 3:
                        JOptionPane.showMessageDialog(null, cafeteria.mostrarClientes());
                        break;

                    case 4:
                        JOptionPane.showMessageDialog(null, cafeteria.mostrarProductos());
                        break;

                    case 5:
                        JOptionPane.showMessageDialog(null, cafeteria.mostrarPedidos());
                        break;

                    case 6:
                        JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "Opción inválida.");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debes ingresar un número válido.");
            }
        } while (opcion != 6);
    }

    public static void crearPedido(CafeteriaService cafeteria) {
        try {
            String nombreCliente = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
            if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nombre del cliente inválido.");
                return;
            }

            String nombreProducto = JOptionPane.showInputDialog("Ingrese el nombre del producto:");
            if (nombreProducto == null || nombreProducto.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nombre del producto inválido.");
                return;
            }

            String entradaPrecio = JOptionPane.showInputDialog("Ingrese el precio del producto:");
            if (entradaPrecio == null || entradaPrecio.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Precio inválido.");
                return;
            }

            double precioProducto = Double.parseDouble(entradaPrecio);

            Pedido pedido = cafeteria.crearPedido(
                    nombreCliente.trim(),
                    nombreProducto.trim(),
                    precioProducto
            );

            JOptionPane.showMessageDialog(
                    null,
                    "Pedido creado correctamente.\n\n" + pedido.mostrarPedido()
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El precio debe ser numérico.");
        }
    }

    public static void agregarProductoAPedido(CafeteriaService cafeteria) {
        try {
            String nombreCliente = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
            if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nombre del cliente inválido.");
                return;
            }

            String entradaIdPedido = JOptionPane.showInputDialog("Ingrese el ID del pedido:");
            if (entradaIdPedido == null || entradaIdPedido.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "ID del pedido inválido.");
                return;
            }

            int idPedido = Integer.parseInt(entradaIdPedido);

            String nombreProducto = JOptionPane.showInputDialog("Ingrese el nombre del producto a agregar:");
            if (nombreProducto == null || nombreProducto.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nombre del producto inválido.");
                return;
            }

            String entradaPrecio = JOptionPane.showInputDialog("Ingrese el precio del producto:");
            if (entradaPrecio == null || entradaPrecio.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Precio inválido.");
                return;
            }

            double precioProducto = Double.parseDouble(entradaPrecio);

            boolean agregado = cafeteria.agregarProductoAPedido(
                    nombreCliente.trim(),
                    idPedido,
                    nombreProducto.trim(),
                    precioProducto
            );

            if (agregado) {
                JOptionPane.showMessageDialog(null, "Producto agregado al pedido correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ese pedido para ese cliente.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Debes ingresar valores numéricos válidos.");
        }
    }
}