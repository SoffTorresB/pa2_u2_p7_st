package com.uce.pa2.u2;

import java.util.Optional;

import com.uce.pa2.u2.pedidos.application.PedidoService;
import com.uce.pa2.u2.pedidos.domain.model.Pedido;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("[Prueba CRUD de Pedido]");

        Pedido pedido = new Pedido();
        pedido.setProducto("Producto de prueba");       
        pedido.setPrecio(100.0);
        pedido.setCantidad(2);
        pedido.setFecha("2023-06-01");
        pedido.setNumero("12345");
        this.pedidoService.guardar(pedido);
        Integer pedidoId = pedido.getId();
        System.out.println("CREATE: pedido guardado con ID " + pedidoId);

        Optional<Pedido> pedidoEncontrado = this.pedidoService.buscarPorId(pedidoId);
        if (pedidoEncontrado.isEmpty()) {
            throw new IllegalStateException("READ falló: no se encontró el pedido " + pedidoId);
        }
        System.out.println("READ por ID: " + pedidoEncontrado.get());
        System.out.println("READ todos: " + this.pedidoService.listarTodos().size() + " pedido(s)");

        Pedido pedidoActualizado = pedidoEncontrado.get();
        pedidoActualizado.setPrecio(200.0);
        this.pedidoService.actualizar(pedidoActualizado);

        Optional<Pedido> pedidoTrasActualizar = this.pedidoService.buscarPorId(pedidoId);
        if (pedidoTrasActualizar.isEmpty() || pedidoTrasActualizar.get().getPrecio() != 200.0) {
            throw new IllegalStateException("UPDATE falló para el pedido " + pedidoId);
        }
        System.out.println("UPDATE: nuevo precio = " + pedidoTrasActualizar.get().getPrecio());

        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("12345");
        if (pedidoByNumber.isEmpty()) {
            throw new IllegalStateException("READ por número falló");
        }
        System.out.println("READ por número: " + pedidoByNumber.get());

        this.pedidoService.eliminar(pedidoId);
        if (this.pedidoService.buscarPorId(pedidoId).isPresent()) {
            throw new IllegalStateException("DELETE falló para el pedido " + pedidoId);
        }
        System.out.println("DELETE: pedido " + pedidoId + " eliminado");

        return 0;
    }
}