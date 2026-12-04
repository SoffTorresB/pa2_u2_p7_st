package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Pago;
import com.uce.pa2.u2.pedidos.domain.repository.PagoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class PagoRepositoryImpl implements PagoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pago pago) {
        this.entityManager.persist(pago);
    }

    @Override
    public Optional<Pago> read(Integer id) {
        System.out.println("[NamedNativeQuery] Pago.buscarPorIdNative");
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorIdNative", Pago.class);
        query.setParameter("id", id);
        List<Pago> pagos = query.getResultList();
        return pagos.isEmpty() ? Optional.empty() : Optional.of(pagos.get(0));
    }

    @Override
    public List<Pago> readAll() {
        System.out.println("[NamedNativeQuery] Pago.listarTodosNative");
        return this.entityManager.createNamedQuery("Pago.listarTodosNative", Pago.class).getResultList();
    }

    @Override
    public void update(Pago pago) {
        this.entityManager.merge(pago);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }
}
