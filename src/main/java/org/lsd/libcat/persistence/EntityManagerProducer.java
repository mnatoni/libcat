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
package org.lsd.libcat.persistence;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceConfiguration;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.lsd.libcat.model.Catalog;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

/**
 * The producer of the entity manager.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@ApplicationScoped
@SuppressWarnings("unused") // this class is unused in the remaining source code by design
public class EntityManagerProducer {

    /**
     * The logger.
     */
    private static final Logger L = LoggerFactory.getLogger(EntityManagerProducer.class);

    /**
     * The virtually useless &mdash; since no one will use it outside of this module &mdash; persistence unit name.
     */
    private static final String PERSISTENCE_UNIT_NAME = "libcat";

    /**
     * The entity manager factory as a singleton
     */
    private static EntityManagerFactory entityManagerFactory;

    /**
     * The JNDI name of the data source that the application will use.
     */
    @Inject
    @ConfigProperty(name = "persistence.data_source")
    private Optional<String> dataSource;

    /**
     * Logs all SQL statements.
     */
    @Inject
    @ConfigProperty(name = "hibernate.show_sql", defaultValue = "false")
    private Optional<Boolean> showSQL;

    /**
     * Pretty print the SQL in the log and console.
     */
    @Inject
    @ConfigProperty(name = "hibernate.format_sql", defaultValue = "false")
    private Optional<Boolean> formatSQL;

    /**
     * If true, Hibernate will generate comments inside the SQL, for easier debugging.
     */
    @Inject
    @ConfigProperty(name = "hibernate.use_sql_comments", defaultValue = "false")
    private Optional<Boolean> useSQLComments;

    /**
     * If true, Hibernate will update the database schema.
     *
     * <p>This is almost unsafe in production.</p>
     *
     * @see <a href="https://stackoverflow.com/questions/221379">Hibernate: hbm2ddl.auto=update in production?</a>
     */
    @Inject
    @ConfigProperty(name = "hibernate.hbm2ddl.update", defaultValue = "false")
    private Optional<Boolean> update;

    /**
     * Fabricates an entity manager bean.
     *
     * @return an entity manager
     */
    @Produces
    public EntityManager create() {
        // configuration checking
        if (dataSource.isEmpty() || showSQL.isEmpty() || formatSQL.isEmpty() || useSQLComments.isEmpty() || update.isEmpty()) {
            L.error("Configuration panic: Missing property");
            throw new IllegalStateException("Configuration panic.");
        }

        String auto = update.get() ? "update" : "none";
        if (entityManagerFactory == null)
            // none of the following optionals can be absent
            entityManagerFactory = new PersistenceConfiguration(PERSISTENCE_UNIT_NAME)
                    .jtaDataSource(dataSource.orElseThrow(() -> new IllegalArgumentException("Data source missing")))
                    .managedClass(Catalog.class)
                    .property("hibernate.show_sql", showSQL.get())
                    .property("hibernate.format_sql", formatSQL.get())
                    .property("hibernate.use_sql_comments", useSQLComments.get())
                    .property("hibernate.hbm2ddl.auto", update.get())
                    .createEntityManagerFactory();

        return entityManagerFactory.createEntityManager();
    } // create()

} // EntityManagerProducer
