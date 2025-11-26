/*
    This file is part of libcat
    Copyright (C) MMXXV Lowbrow Software Development

    libcat is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    libcat is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with libcat.  If not, see <http://www.gnu.org/licenses/>.
 */
package org.lsd.libcat.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.validation.constraints.NotNull;
import org.lsd.libcat.model.Catalog;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

/**
 * Data repository for the catalogs.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@ApplicationScoped
public class CatalogRepository {

    /**
     * The logger.
     */
    private static final Logger L = LoggerFactory.getLogger(CatalogRepository.class);

    /**
     * Reference to the entity manager.
     *
     * <p>The entity manager is instantiated by the {@link org.lsd.libcat.persistence.EntityManagerProducer}.</p>
     */
    @Inject
    private EntityManager entityManager;

    /**
     * Creates a catalog in the database (if it does not already exist).
     *
     * @param catalog {@link Catalog} the catalog to create
     * @return {@link Catalog} the just created catalog
     */
    public Catalog create(@NotNull Catalog catalog) {
        EntityTransaction trx = entityManager.getTransaction();

        try {
            trx.begin();
            if (entityManager.find(Catalog.class, catalog.getName()) == null) {
                entityManager.persist(catalog);
                entityManager.flush();
            }
            trx.commit();
        } catch (Exception e) {
            L.error("{} caught when creating catalog {}: {}", e.getClass().getName(), catalog.getName(), e.getMessage());
            trx.rollback();
        }

        return catalog;
    } // create()

    /**
     * Lists all the catalogs existing in the database.
     *
     * @return {@link List< Catalog >} a list of catalogs
     */
    @SuppressWarnings("unchecked")  // unchecked assignment is an 'unavoidable generic type problems due to raw APIs'
    public List<Catalog> list() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Catalog> cq = cb.createQuery(Catalog.class);
        Root<Catalog> root = cq.from(Catalog.class);
        cq.select(root);
        Query q = entityManager.createQuery(cq);
        return q.getResultList();
    } // list()

    /**
     * Lists all the catalogs existing in the database belonging to the specified owner.
     *
     * @param owner {@link String} the specified owner
     * @return {@link List<Catalog>} a list of catalogs
     */
    @SuppressWarnings("unchecked")  // unchecked assignment is an 'unavoidable generic type problems due to raw APIs'
    public List<Catalog> list(@NotNull String owner) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Catalog> cq = cb.createQuery(Catalog.class);
        Root<Catalog> root = cq.from(Catalog.class);
        cq.select(root).where(cb.equal(root.get("owner"), owner));
        Query q = entityManager.createQuery(cq);
        return q.getResultList();
    } // list()

    /**
     * Lists all the catalogs existing in the database with the active flag set to the given value.
     *
     * @param active the required active flag value
     * @return {@link List<Catalog>} a list of catalogs
     */
    @SuppressWarnings("unchecked")  // unchecked assignment is an 'unavoidable generic type problems due to raw APIs'
    public List<Catalog> list(boolean active) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Catalog> cq = cb.createQuery(Catalog.class);
        Root<Catalog> root = cq.from(Catalog.class);
        cq.select(root).where(cb.equal(root.get("active"), active));
        Query q = entityManager.createQuery(cq);
        return q.getResultList();
    } // list()

    /**
     * Lists all the catalogs existing in the database belonging to the specified owner and with the active flag set
     * to the given value.
     *
     * @param owner {@link String} the specified owner
     * @param active the required active flag value
     * @return {@link List<Catalog>} a list of catalogs
     */
    @SuppressWarnings("unchecked")  // unchecked assignment is an 'unavoidable generic type problems due to raw APIs'
    public List<Catalog> list(@NotNull String owner, boolean active) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Catalog> cq = cb.createQuery(Catalog.class);
        Root<Catalog> root = cq.from(Catalog.class);
        cq.select(root).where(cb.and(cb.equal(root.get("owner"), owner), cb.equal(root.get("active"), active)));
        Query q = entityManager.createQuery(cq);
        return q.getResultList();
    } // list()

    /**
     * Gets the catalog with the given name.
     *
     * @param name {@link String} the given identifier
     * @return {@link Optional<Catalog>} the person, if it exists
     */
    public Optional<Catalog> read(String name) {
        return Optional.of(entityManager.find(Catalog.class, name));
    } // read()

    /**
     * Updates an existing catalog with the given one.
     *
     * @param catalog {@link Catalog} the catalog to update
     * @return {@link Catalog} the updated catalog
     */
    public Catalog update(@NotNull Catalog catalog) {
        EntityTransaction trx = entityManager.getTransaction();

        try {
            trx.begin();
            if (entityManager.find(Catalog.class, catalog.getName()) != null) {
                catalog = entityManager.merge(catalog);
                entityManager.flush();
            }
            trx.commit();
        } catch (Exception e) {
            L.error("{} caught when updating catalog {}: {}", e.getClass().getName(), catalog.getName(),
                    e.getMessage());
            trx.rollback();
        }

        return catalog;
    } // update()

} // CatalogRepository
