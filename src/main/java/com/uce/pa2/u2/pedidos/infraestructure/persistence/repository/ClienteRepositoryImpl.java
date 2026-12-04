package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Cliente;
import com.uce.pa2.u2.pedidos.domain.repository.ClienteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public Optional<Cliente> read(Integer id) {
        System.out.println("[NamedNativeQuery] Cliente.buscarPorIdNative");
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorIdNative", Cliente.class);
        query.setParameter("id", id);
        List<Cliente> clientes = query.getResultList();
        return clientes.isEmpty() ? Optional.empty() : Optional.of(clientes.get(0));
    }

    @Override
    public List<Cliente> readAll() {
        System.out.println("[NamedNativeQuery] Cliente.listarTodosNative");
        return this.entityManager.createNamedQuery("Cliente.listarTodosNative", Cliente.class).getResultList();
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }
}
