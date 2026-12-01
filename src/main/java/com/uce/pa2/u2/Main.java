package com.uce.pa2.u2;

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
       
 
        return 0;
    }
 
 
 
}