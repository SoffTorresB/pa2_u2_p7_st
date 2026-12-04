package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Categoria;
import com.uce.pa2.u2.pedidos.domain.repository.CategoriaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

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
        return Optional.ofNullable(this.entityManager.find(Categoria.class, id));
    }

    @Override
    public List<Categoria> readAll() {
        System.out.println("[NativeQuery] CategoriaRepositoryImpl.readAll: SELECT * FROM categoria");
        List<?> resultados = this.entityManager
                .createNativeQuery("SELECT * FROM categoria", Categoria.class)
                .getResultList();
        return resultados.stream().map(Categoria.class::cast).toList();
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
