package com.uce.pa2.u2;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.application.PedidoService;
import com.uce.pa2.u2.pedidos.domain.model.Pedido;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
 
    @Inject
    private PedidoService pedidoService;
 
    public static void main(String... args) {
 
        io.quarkus.runtime.Quarkus.run(Main.class, args);
 
    }
 
    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello, Quarkus!");
 
 
   
        Pedido pedido2 = new Pedido();
        pedido2.setNumero("PED-001");
        pedido2.setProducto("Laptop");
        pedido2.setPrecio(1500.0);
 
       pedidoService.guardar(pedido2);
 
    //BuscarPorNumeroNamed
      Optional<Pedido> pedidoEncontrado=  pedidoService.buscarPorNumeroNamed("PED-001");
       
      System.out.println("Pedido Encontrado por número(Named): " + pedidoEncontrado);
 
      //buscar por producto Named
 
      Optional<Pedido> pedidoEncontrado2 = pedidoService.buscarPorProductoNamed("Laptop");
   System.out.println("Pedido Encontrado por producto(Named): " + pedidoEncontrado2);
     
 
 
 
       //BuscarPorNumeroNamedNative
      Optional<Pedido> pedidoEncontrado3=  pedidoService.buscarPorNumeroNamedNative("PED-001");
       
      System.out.println("Pedido Encontrado por número(NamedNative): " + pedidoEncontrado3);
 
            //buscar por producto NamedNative
 
      Optional<Pedido> pedidoEncontrado4 = pedidoService.buscarPorProductoNamedNative("Laptop");
   System.out.println("Pedido Encontrado por producto(NamedNative): " + pedidoEncontrado4);

 
        // Buscar por número usando Criteria
        Optional<Pedido> pedidoEncontrado5 = pedidoService.buscarPorNumeroCriteria("PED-002");
        System.out.println("Pedido Encontrado por número(Criteria): " + pedidoEncontrado5);
    
 
        System.out.println("------------------------------------------------------------");
        imprimirPedidos("SELECT * FROM Pedidos (sin criterios)",
                pedidoService.buscarTodosFiltros(null, null, null));
        imprimirPedidos("SELECT * FROM Pedidos WHERE numero = 'PED-001' (1 criterio)",
                pedidoService.buscarTodosFiltros("PED-001", null, null));
        imprimirPedidos("SELECT * FROM Pedidos WHERE numero = 'PED-001' AND producto = 'Laptop' (2 criterios)",
                pedidoService.buscarTodosFiltros("PED-001", "Laptop", null));
        imprimirPedidos("SELECT * FROM Pedidos WHERE numero = 'PED-001' AND producto = 'Laptop' AND precio >= 1000 (3 criterios)",
                pedidoService.buscarTodosFiltros("PED-001", "Laptop", 1000.0));

        return 0;
    }

    private void imprimirPedidos(String consulta, List<Pedido> pedidos) {
        System.out.println("\n" + consulta);
        if (pedidos.isEmpty()) {
            System.out.println("  Sin resultados");
            return;
        }
        for (Pedido pedido : pedidos) {
            System.out.println("  " + pedido);
        }
    }
}