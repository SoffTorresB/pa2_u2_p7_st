package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Pedido;
import com.uce.pa2.u2.pedidos.domain.repository.PedidoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public Optional<Pedido> read(Integer id) {
        return Optional.ofNullable(this.entityManager.find(Pedido.class, id));
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pedido> readByNumber(String numero) {
        // Implementacion de la interfaz TypeQuery
        // this.EntityManager.createQuery("Consulta JPQL", Clase con la que trabaja)

        TypedQuery<Pedido> query = this.entityManager.createQuery(
                "SELECT p FROM Pedido p WHERE p.numero = :numeroVariable",
                Pedido.class);
        query.setParameter("numeroVariable", numero);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> myQuery = this.entityManager.createQuery("SELECT p FROM Pedido p", Pedido.class);
        return myQuery.getResultList();
    }

    @Override
    public Optional<Pedido> readByNumberNative(String numero) {
        Query myquery = this.entityManager
                .createNativeQuery("Select * from pedidos p WHERE p.pdd_numero=:numeroVariable", Pedido.class);
        myquery.setParameter("numeroVariable", numero);
        Pedido p = (Pedido) myquery.getSingleResult();

        return Optional.ofNullable(p);
    }

    @Override
    public List<Pedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM pedidos");
        return myQuery.getResultList();

    }

    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        miQuery.setParameter("numeroVariable", numero);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductNamed(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        miQuery.setParameter("productoVariable", producto);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductNamedNative(String producto) {
        System.out.println("Implementacion de readByProductNamedNative");
        Query myquery = this.entityManager
                .createNativeQuery("Select * from pedidos p WHERE p.pdd_producto=:productoVariable", Pedido.class);
        myquery.setParameter("productoVariable", producto);
        Pedido p = (Pedido) myquery.getSingleResult();
        return Optional.ofNullable(p);

    }

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
        System.out.println("Implementacion de readByNumberNamedNative");
        Query myquery = this.entityManager
                .createNativeQuery("Select * from pedidos p WHERE p.pdd_numero=:numeroVariable", Pedido.class);
        myquery.setParameter("numeroVariable", numero);
        Pedido p = (Pedido) myquery.getSingleResult();
        return Optional.ofNullable(p); 
    }

}
