package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Producto;
import com.uce.pa2.u2.pedidos.domain.repository.ProductoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Producto producto) {
        this.entityManager.persist(producto);
    }

    @Override
    public Optional<Producto> read(Integer id) {
        System.out.println("[NamedNativeQuery] Producto.buscarPorIdNative");
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorIdNative", Producto.class);
        query.setParameter("id", id);
        List<Producto> productos = query.getResultList();
        return productos.isEmpty() ? Optional.empty() : Optional.of(productos.get(0));
    }

    @Override
    public List<Producto> readAll() {
        System.out.println("[NamedNativeQuery] Producto.listarTodosNative");
        return this.entityManager.createNamedQuery("Producto.listarTodosNative", Producto.class).getResultList();
    }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }
}
