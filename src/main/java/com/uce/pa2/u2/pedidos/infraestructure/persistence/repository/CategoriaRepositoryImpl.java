package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Categoria;
import com.uce.pa2.u2.pedidos.domain.repository.CategoriaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class CategoriaRepositoryImpl implements CategoriaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Categoria categoria) {
        this.entityManager.persist(categoria);
    }

    @Override
    public Optional<Categoria> read(Integer id) {
        System.out.println("[NamedNativeQuery] Categoria.buscarPorIdNative");
        TypedQuery<Categoria> query = this.entityManager.createNamedQuery("Categoria.buscarPorIdNative", Categoria.class);
        query.setParameter("id", id);
        List<Categoria> categorias = query.getResultList();
        return categorias.isEmpty() ? Optional.empty() : Optional.of(categorias.get(0));
    }

    @Override
    public List<Categoria> readAll() {
        System.out.println("[NamedNativeQuery] Categoria.listarTodosNative");
        return this.entityManager.createNamedQuery("Categoria.listarTodosNative", Categoria.class).getResultList();
    }

    @Override
    public void update(Categoria categoria) {
        this.entityManager.merge(categoria);
    }

    @Override
    public void delete(Integer id) {
        this.read(id).ifPresent(this.entityManager::remove);
    }
}
