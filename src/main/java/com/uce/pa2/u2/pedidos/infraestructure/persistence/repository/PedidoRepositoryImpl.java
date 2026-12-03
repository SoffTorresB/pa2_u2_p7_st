package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Pedido;
import com.uce.pa2.u2.pedidos.domain.repository.PedidoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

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
        return query.getResultStream().findFirst();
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
        List<?> pedidos = myquery.getResultList();
        return pedidos.isEmpty()
                ? Optional.empty()
                : Optional.of((Pedido) pedidos.get(0));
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
        List<?> pedidos = myquery.getResultList();
        return pedidos.isEmpty()
                ? Optional.empty()
                : Optional.of((Pedido) pedidos.get(0));
    }

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
        System.out.println("Implementacion de readByNumberNamedNative");
        Query myquery = this.entityManager
                .createNativeQuery("Select * from pedidos p WHERE p.pdd_numero=:numeroVariable", Pedido.class);
        myquery.setParameter("numeroVariable", numero);
        List<?> pedidos = myquery.getResultList();
        return pedidos.isEmpty()
                ? Optional.empty()
                : Optional.of((Pedido) pedidos.get(0));
    }

    @Override
    public Optional<Pedido> readByNumberCriteria(String numeroParametro) {
        // 1. Creamos la clase que va a construir la consulta
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
        // 2. Definimos la clase que va a contener el resultado de la consulta
        CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);
        // 3. Definimos la tabla de la que vamos a consultar
        Root<Pedido> entidad = miQuery.from(Pedido.class);
        // 4. Definimos la condicion de la consulta
        // Cada condicion se define como un predicado que puede ser and, o se pueden
        // concatenar varios predicados
        Predicate condicion = miBuilder.equal(entidad.get("numero"), numeroParametro);
        // 5. Definimos el SELECT de la consulta
        miQuery.select(entidad).where(condicion);

        TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo) {
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);
        Root<Pedido> entidad = miQuery.from(Pedido.class);

        List<Predicate> condiciones = new ArrayList<>();

        // numero = numero
        if (numero != null) {
            condiciones.add(miBuilder.equal(entidad.get("numero"), numero));
        }

        // producto = producto
        if (producto != null) {
            Predicate condicionProducto = miBuilder.equal(entidad.get("producto"), producto);
            condiciones.add(condicionProducto);
        }

        // precio >= precioMinimo
        if (precioMinimo != null) {
            condiciones.add(miBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo));
        }

        miQuery.select(entidad).where(condiciones.toArray(new Predicate[0]));
        TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
        return query.getResultList();
    }
}
